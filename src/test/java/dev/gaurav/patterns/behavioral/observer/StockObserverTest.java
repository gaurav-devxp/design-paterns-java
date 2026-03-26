package dev.gaurav.patterns.behavioral.observer;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit and integration tests for the Observer pattern: {@link Stock}, observers.
 */
@DisplayName("Observer: Stock market price notifications")
class StockObserverTest {

    private Stock apple;
    private AuditLogObserver audit;
    private PriceAlertObserver alert;

    @BeforeEach
    void setUp() {
        apple = new Stock("AAPL", new BigDecimal("150.00"));
        audit = new AuditLogObserver();
        alert = new PriceAlertObserver("AAPL-200", new BigDecimal("200.00"));
    }

    // -------------------------------------------------------------------------
    // Subscription management
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("Subscription management")
    class Subscription {

        @Test
        @DisplayName("subscribe() registers observer; observerCount() increases")
        void subscribe_registersObserver() {
            apple.subscribe(audit);
            assertEquals(1, apple.observerCount());
        }

        @Test
        @DisplayName("Subscribing the same observer twice does not register it twice")
        void subscribe_ignoreDuplicates() {
            apple.subscribe(audit);
            apple.subscribe(audit);
            assertEquals(1, apple.observerCount());
        }

        @Test
        @DisplayName("unsubscribe() removes observer; returns true")
        void unsubscribe_removesObserver() {
            apple.subscribe(audit);
            assertTrue(apple.unsubscribe(audit));
            assertEquals(0, apple.observerCount());
        }

        @Test
        @DisplayName("unsubscribe() on non-registered observer returns false")
        void unsubscribe_returnsFalseForUnregistered() {
            assertFalse(apple.unsubscribe(audit));
        }

        @Test
        @DisplayName("subscribe() throws NullPointerException for null observer")
        void subscribe_throwsForNull() {
            assertThrows(NullPointerException.class, () -> apple.subscribe(null));
        }
    }

    // -------------------------------------------------------------------------
    // Notification on price change
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("Notifications on price change")
    class Notifications {

        @Test
        @DisplayName("setPrice() notifies all subscribed observers")
        void setPrice_notifiesAllObservers() {
            apple.subscribe(audit);
            apple.subscribe(alert);

            apple.setPrice(new BigDecimal("155.00"));

            assertAll(
                    () -> assertEquals(1, audit.logSize(), "Audit should have 1 entry"),
                    () -> assertEquals(0, alert.alertCount(), "Alert should not fire below threshold")
            );
        }

        @Test
        @DisplayName("setPrice() does NOT notify when price is unchanged")
        void setPrice_noNotificationWhenPriceUnchanged() {
            apple.subscribe(audit);
            apple.setPrice(new BigDecimal("150.00"));   // same as initial
            assertEquals(0, audit.logSize(), "No notification for unchanged price");
        }

        @Test
        @DisplayName("Unsubscribed observers do NOT receive notifications")
        void unsubscribed_observerDoesNotReceiveNotification() {
            apple.subscribe(audit);
            apple.unsubscribe(audit);
            apple.setPrice(new BigDecimal("160.00"));
            assertEquals(0, audit.logSize());
        }

        @Test
        @DisplayName("Multiple price changes produce one log entry per change")
        void multipleChanges_produceSeparateLogEntries() {
            apple.subscribe(audit);
            apple.setPrice(new BigDecimal("155.00"));
            apple.setPrice(new BigDecimal("160.00"));
            apple.setPrice(new BigDecimal("158.00"));
            assertEquals(3, audit.logSize());
        }
    }

    // -------------------------------------------------------------------------
    // PriceAlertObserver
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("PriceAlertObserver threshold")
    class AlertTests {

        @Test
        @DisplayName("Alert fires when price crosses threshold from below")
        void alert_firesWhenPriceCrossesThreshold() {
            apple.subscribe(alert);
            apple.setPrice(new BigDecimal("200.00"));   // crosses $200
            assertEquals(1, alert.alertCount());
        }

        @Test
        @DisplayName("Alert does NOT fire again if price stays above threshold")
        void alert_doesNotFireRepeatedly() {
            apple.subscribe(alert);
            apple.setPrice(new BigDecimal("200.00"));  // fires
            apple.setPrice(new BigDecimal("205.00"));  // already above — no fire
            assertEquals(1, alert.alertCount());
        }

        @Test
        @DisplayName("Alert does NOT fire when price rises but stays below threshold")
        void alert_doesNotFireBelowThreshold() {
            apple.subscribe(alert);
            apple.setPrice(new BigDecimal("190.00"));
            assertEquals(0, alert.alertCount());
        }
    }

    // -------------------------------------------------------------------------
    // AuditLogObserver
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("AuditLogObserver")
    class AuditTests {

        @Test
        @DisplayName("Log entry records ticker, old price, and new price")
        void audit_logEntryContainsAllFields() {
            apple.subscribe(audit);
            apple.setPrice(new BigDecimal("160.00"));

            String entry = audit.getLog().get(0);
            assertAll(
                    () -> assertTrue(entry.contains("AAPL")),
                    () -> assertTrue(entry.contains("150.00")),
                    () -> assertTrue(entry.contains("160.00"))
            );
        }

        @Test
        @DisplayName("getLog() returns an unmodifiable view")
        void audit_getLogIsUnmodifiable() {
            assertThrows(UnsupportedOperationException.class,
                    () -> audit.getLog().add("tamper"));
        }
    }

    // -------------------------------------------------------------------------
    // Stock construction guard clauses
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("Stock construction")
    class Construction {

        @Test
        @DisplayName("Throws for blank ticker")
        void stock_throwsForBlankTicker() {
            assertThrows(IllegalArgumentException.class,
                    () -> new Stock("  ", new BigDecimal("100")));
        }

        @Test
        @DisplayName("Throws for zero initial price")
        void stock_throwsForZeroPrice() {
            assertThrows(IllegalArgumentException.class,
                    () -> new Stock("TSLA", BigDecimal.ZERO));
        }

        @Test
        @DisplayName("setPrice() throws for negative price")
        void setPrice_throwsForNegative() {
            assertThrows(IllegalArgumentException.class,
                    () -> apple.setPrice(new BigDecimal("-1")));
        }
    }
}
