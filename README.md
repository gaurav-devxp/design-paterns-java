# Java Design Patterns

A professional reference implementation of the **Gang of Four (GoF) Design Patterns** in Java 21,
organised by category with real-world examples and comprehensive JUnit 5 unit tests.

---

## Project Structure

```
src/
├── main/java/dev/gaurav/
│   ├── Main.java                               ← Demo runner for all implemented patterns
│   └── patterns/
│       ├── creational/                         ← ✅ Implemented (99 tests)
│       │   ├── singleton/
│       │   │   └── ConfigurationManager
│       │   ├── factorymethod/
│       │   │   ├── Notification (sealed)
│       │   │   ├── EmailNotification (record)
│       │   │   ├── SmsNotification (record)
│       │   │   ├── PushNotification (record)
│       │   │   ├── NotificationSender (abstract creator)
│       │   │   ├── EmailNotificationSender
│       │   │   ├── SmsNotificationSender
│       │   │   └── PushNotificationSender
│       │   ├── abstractfactory/
│       │   │   ├── UIComponentFactory (abstract factory)
│       │   │   ├── Button / TextField / Checkbox (product interfaces)
│       │   │   ├── LightButton / LightTextField / LightCheckbox / LightThemeFactory
│       │   │   ├── DarkButton / DarkTextField / DarkCheckbox / DarkThemeFactory
│       │   │   └── UIApplication (client)
│       │   ├── builder/
│       │   │   ├── HttpMethod (enum)
│       │   │   └── HttpRequest + HttpRequest.Builder
│       │   └── prototype/
│       │       ├── Prototype<T> (interface)
│       │       ├── Inventory (mutable nested object — deep copy demo)
│       │       ├── GameCharacter (abstract prototype)
│       │       ├── Warrior / Mage / Archer (concrete prototypes)
│       │       └── CharacterPrototypeRegistry
│       ├── behavioral/                         ← 🔜 Coming soon
│       └── structural/                         ← 🔜 Coming soon
└── test/java/dev/gaurav/patterns/creational/
    ├── singleton/ConfigurationManagerTest       13 tests
    ├── factorymethod/NotificationSenderTest     13 tests
    ├── abstractfactory/UIComponentFactoryTest   22 tests
    ├── builder/HttpRequestBuilderTest           27 tests
    └── prototype/GameCharacterPrototypeTest     24 tests
```

---

## Tech Stack

| Tool        | Version  |
|-------------|----------|
| Java        | 21 (LTS) |
| Maven       | 3.x      |
| JUnit       | 5.11.0   |
| Surefire    | 3.3.1    |

**Java 21 features used:** `sealed interface`, `record`, text blocks, `Optional`,
exhaustive `switch` expressions on sealed types, `var`.

---

## Running the Project

**Run all tests:**
```bash
mvn test
```

**Run the demo (Main.java):**
```bash
mvn compile exec:java -Dexec.mainClass="dev.gaurav.Main"
```

**Test results summary:**
```
Tests run: 99, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

---

## Creational Patterns

Creational patterns deal with object creation mechanisms, aiming to create objects in a manner
suitable to the situation. They abstract the instantiation process, making a system independent
of how its objects are created, composed, and represented.

---

### 1. Singleton

**Package:** `dev.gaurav.patterns.creational.singleton`

**Intent:** Ensure a class has only one instance and provide a global point of access to it.

**Example:** `ConfigurationManager` — application-wide configuration registry loaded once
and shared across the system.

**Implementation:** Uses the **Initialization-on-Demand Holder** idiom (Bill Pugh Singleton).
The inner `Holder` class is not loaded until `getInstance()` is called; the JVM guarantees
class initialization is atomic, providing thread-safety with zero synchronization overhead.

```java
// Access the singleton
ConfigurationManager config = ConfigurationManager.getInstance();
config.getProperty("app.name");              // "Design Patterns Reference"
config.setProperty("feature.dark-mode", "enabled");

// Both references point to the identical object
assertSame(ConfigurationManager.getInstance(), ConfigurationManager.getInstance());
```

**Key decisions:**
- `final` class — prevents subclassing
- `private` constructor — no external instantiation
- Holder idiom over `volatile` double-checked locking — simpler, equally correct
- `getAllProperties()` returns an unmodifiable view — prevents external mutation

**When to use:**
- A single shared resource must coordinate actions across the system (config, thread pool, cache)

**Trade-offs:**
- Violates Single Responsibility Principle (controls its own lifecycle)
- Makes unit testing harder due to global mutable state
- Can mask poor design through hidden dependencies

---

### 2. Factory Method

**Package:** `dev.gaurav.patterns.creational.factorymethod`

**Intent:** Define an interface for creating an object, but let subclasses decide which class
to instantiate. Factory Method lets a class defer instantiation to subclasses.

**Example:** `NotificationSender` — sends notifications via different channels (Email, SMS,
Push) without the `send()` algorithm knowing which concrete type it works with.

**Key distinction from Simple Factory:** The factory method is `abstract` and overridden in
subclasses. Adding a new notification type requires only a new `NotificationSender` subclass —
no modification to existing code (Open/Closed Principle).

```java
// Creator hierarchy
NotificationSender sender = new EmailNotificationSender("Security Alert");
sender.send("user@example.com", "Your password was changed.");
// → EMAIL | To: user@example.com | Subject: Security Alert | Body: Your password was changed.

// Product hierarchy uses sealed interface + records (Java 21)
Notification n = sender.createNotification("user@example.com", "Hello");
String label = switch (n) {              // exhaustive — no default needed
    case EmailNotification e -> "email";
    case SmsNotification   s -> "sms";
    case PushNotification  p -> "push";
};
```

**Structure:**

```
NotificationSender (abstract creator)
├── createNotification()   ← factory method (abstract)
└── send()                 ← algorithm that uses the product

EmailNotificationSender    SmsNotificationSender    PushNotificationSender
└── createNotification()   └── createNotification()  └── createNotification()
        ↓                          ↓                          ↓
  EmailNotification          SmsNotification           PushNotification
     (record)                   (record)                   (record)
         └──────────── sealed interface Notification ───────────┘
```

**When to use:**
- A class cannot anticipate the class of objects it must create
- Subclasses should be able to specify the objects they create
- You want to add new product variants without modifying existing code

---

### 3. Abstract Factory

**Package:** `dev.gaurav.patterns.creational.abstractfactory`

**Intent:** Provide an interface for creating families of related or dependent objects without
specifying their concrete classes.

**Example:** `UIComponentFactory` — produces complete families of themed UI components.
Switching from Light to Dark theme requires only changing the factory; the client
(`UIApplication`) requires zero code changes.

**Key distinction from Factory Method:** Abstract Factory creates *families* of related products
via multiple factory methods in a single object. Factory Method creates *one* product via
inheritance.

```java
// Client is fully decoupled from concrete types
UIComponentFactory factory = new DarkThemeFactory();   // swap to LightThemeFactory — nothing else changes
UIApplication app = new UIApplication(factory);

app.getSubmitButton().render();      // <button class='btn-dark'>Sign In</button>
app.getUsernameField().render();     // <input class='input-dark' placeholder='Enter username' />
```

**Structure:**

```
UIComponentFactory (interface)
├── createButton(label)
├── createTextField(placeholder)
└── createCheckbox(label, checked)
        ↑                         ↑
LightThemeFactory           DarkThemeFactory
├── LightButton             ├── DarkButton
├── LightTextField          ├── DarkTextField
└── LightCheckbox           └── DarkCheckbox
```

**When to use:**
- A system must be independent of how its products are created
- Products are designed to be used together as a consistent family
- You want to enforce this family constraint at compile time

---

### 4. Builder

**Package:** `dev.gaurav.patterns.creational.builder`

**Intent:** Separate the construction of a complex object from its representation so that
the same construction process can create different representations.

**Example:** `HttpRequest` — an immutable HTTP request with two required fields and five
optional fields. Mirrors `java.net.http.HttpRequest` from the JDK standard library.

**Problem solved:** The *telescoping constructor* anti-pattern — when a class has many optional
parameters, providing a constructor for every combination is unreadable and error-prone
(positional parameters of the same type are easy to accidentally swap).

```java
HttpRequest request = new HttpRequest.Builder("https://api.example.com/users", HttpMethod.POST)
        .header("Content-Type", "application/json")
        .header("Authorization", "Bearer token123")
        .body("{\"name\": \"Alice\"}")
        .timeout(Duration.ofSeconds(10))
        .followRedirects(false)
        .build();

request.getUrl();                          // "https://api.example.com/users"
request.getMethod();                       // HttpMethod.POST
request.getHeaders();                      // {"Content-Type": "application/json", ...}
request.getBody();                         // Optional["{"name": "Alice"}"]
request.getTimeout();                      // PT10S
```

**Validation at `build()` time:**
```java
// Throws IllegalStateException — GET requests cannot have a body
new HttpRequest.Builder("https://api.example.com", HttpMethod.GET)
        .body("oops")
        .build();
```

**Key decisions:**
- `HttpRequest` constructor is `private` — only the inner `Builder` can create instances
- All fields are `final` — fully immutable after construction
- Collections are defensively copied and wrapped in unmodifiable views
- Business rule validation deferred to `build()` (not individual setters)

**When to use:**
- An object has many optional configuration parameters
- You want readable, named-parameter-style construction
- The object should be immutable once created

---

### 5. Prototype

**Package:** `dev.gaurav.patterns.creational.prototype`

**Intent:** Specify the kinds of objects to create using a prototypical instance, and create
new objects by copying this prototype.

**Example:** `GameCharacter` registry — pre-built character archetypes are cloned on demand.
Construction is expensive once (loading stats, assets, skills); subsequent spawning is a cheap
deep copy.

**Why not `java.lang.Cloneable`?**
`Cloneable` is a marker interface with no methods; the clone contract is implicit, easy to
violate, and requires catching `CloneNotSupportedException`. This implementation uses a
typed `Prototype<T>` interface with an explicit `deepClone()` method, and copy constructors
for safe, readable deep copying.

```java
// Register archetypes once
CharacterPrototypeRegistry registry = new CharacterPrototypeRegistry();
registry.register("warrior", new Warrior("Warrior Archetype"));
registry.register("mage",    new Mage("Mage Archetype"));

// Clone cheaply as needed — each call returns an independent deep copy
GameCharacter hero1 = registry.getClone("warrior");
hero1.setName("Aragorn");
hero1.addToInventory("Andúril");

GameCharacter hero2 = registry.getClone("warrior");
hero2.setName("Boromir");
hero2.addToInventory("Horn of Gondor");

// hero1 and hero2 are independent — modifying one does not affect the other
// The stored prototype is also unaffected by either clone's mutations
```

**Deep copy via copy constructors:**
```java
// In GameCharacter
protected GameCharacter(GameCharacter other) {
    this.name = other.name;
    this.inventory = new Inventory(other.inventory);   // ← deep copy of mutable field
    // ...
}

// In Warrior — chains to parent, then copies Warrior-specific fields
private Warrior(Warrior other) {
    super(other);
    this.shieldBlockChance = other.shieldBlockChance;
}

@Override
public Warrior deepClone() {          // covariant return type
    return new Warrior(this);
}
```

**When to use:**
- Object creation is expensive and structurally similar instances are needed frequently
- The system should be independent of how products are created
- Avoiding subclassing of a creator hierarchy (contrast with Factory Method)

---

## Planned Patterns

### Behavioral (coming soon)

| Pattern            | Intent                                                             |
|--------------------|--------------------------------------------------------------------|
| Chain of Responsibility | Pass requests along a chain of handlers                      |
| Command            | Encapsulate a request as an object                                 |
| Iterator           | Access elements of a collection sequentially                       |
| Mediator           | Reduce chaotic dependencies between objects                        |
| Memento            | Save and restore the state of an object                            |
| Observer           | Define a one-to-many dependency between objects                    |
| State              | Alter an object's behaviour when its internal state changes        |
| Strategy           | Define a family of interchangeable algorithms                      |
| Template Method    | Define a skeleton algorithm; defer steps to subclasses             |
| Visitor            | Separate an algorithm from the objects it operates on              |

### Structural (coming soon)

| Pattern   | Intent                                                                  |
|-----------|-------------------------------------------------------------------------|
| Adapter   | Convert one interface into another that clients expect                  |
| Bridge    | Separate abstraction from its implementation                            |
| Composite | Compose objects into tree structures for part-whole hierarchies         |
| Decorator | Attach additional responsibilities to an object dynamically             |
| Facade    | Provide a simplified interface to a complex subsystem                   |
| Flyweight | Use sharing to support a large number of fine-grained objects           |
| Proxy     | Provide a surrogate or placeholder for another object                   |

---

## References

- *Design Patterns: Elements of Reusable Object-Oriented Software* — Gamma, Helm, Johnson, Vlissides (Gang of Four)
- [Refactoring.Guru — Design Patterns](https://refactoring.guru/design-patterns)
- [Java SE 21 Documentation](https://docs.oracle.com/en/java/javase/21/)
