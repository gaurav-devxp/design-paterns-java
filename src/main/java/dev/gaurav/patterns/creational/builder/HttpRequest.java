package dev.gaurav.patterns.creational.builder;

import java.time.Duration;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.StringJoiner;

/**
 * An immutable HTTP request object constructed via a fluent Builder.
 *
 * <p><b>Pattern:</b> Builder
 *
 * <p><b>Intent:</b> Separate the construction of a complex object from its representation so
 * that the same construction process can create different representations.
 *
 * <p><b>Problem it solves:</b> The "telescoping constructor" anti-pattern — when a class has
 * many optional parameters, providing an overloaded constructor for every combination quickly
 * becomes unreadable and error-prone (positional parameters of the same type are easy to swap).
 * The Builder pattern replaces this with a readable, named-parameter-style API.
 *
 * <p><b>Design decisions:</b>
 * <ul>
 *   <li>{@code url} and {@code method} are required; validated at construction time</li>
 *   <li>All other fields are optional with sensible defaults</li>
 *   <li>The {@code HttpRequest} constructor is {@code private}; instances can only be created
 *       via {@code HttpRequest.Builder}</li>
 *   <li>All fields are {@code final}; collections are defensively copied and wrapped in
 *       unmodifiable views, making {@code HttpRequest} a fully immutable value object</li>
 * </ul>
 *
 * <p><b>Usage example:</b>
 * <pre>{@code
 * HttpRequest request = new HttpRequest.Builder("https://api.example.com/users", HttpMethod.POST)
 *         .header("Content-Type", "application/json")
 *         .header("Authorization", "Bearer token123")
 *         .body("{\"name\": \"Alice\"}")
 *         .timeout(Duration.ofSeconds(10))
 *         .followRedirects(false)
 *         .build();
 * }</pre>
 */
public final class HttpRequest {

    private final String url;
    private final HttpMethod method;
    private final Map<String, String> headers;
    private final Map<String, String> queryParams;
    private final String body;
    private final Duration timeout;
    private final boolean followRedirects;

    private HttpRequest(Builder builder) {
        this.url = builder.url;
        this.method = builder.method;
        this.headers = Collections.unmodifiableMap(new HashMap<>(builder.headers));
        this.queryParams = Collections.unmodifiableMap(new HashMap<>(builder.queryParams));
        this.body = builder.body;
        this.timeout = builder.timeout;
        this.followRedirects = builder.followRedirects;
    }

    public String getUrl() {
        return url;
    }

    public HttpMethod getMethod() {
        return method;
    }

    public Map<String, String> getHeaders() {
        return headers;
    }

    public Map<String, String> getQueryParams() {
        return queryParams;
    }

    public Optional<String> getBody() {
        return Optional.ofNullable(body);
    }

    public Duration getTimeout() {
        return timeout;
    }

    public boolean isFollowRedirects() {
        return followRedirects;
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", "HttpRequest{", "}")
                .add("method=" + method)
                .add("url='" + url + "'")
                .add("headers=" + headers)
                .add("queryParams=" + queryParams)
                .add("body='" + (body != null ? "[present]" : "none") + "'")
                .add("timeout=" + timeout)
                .add("followRedirects=" + followRedirects)
                .toString();
    }

    // -------------------------------------------------------------------------
    // Builder
    // -------------------------------------------------------------------------

    /**
     * Fluent builder for {@link HttpRequest}.
     *
     * <p>Required parameters ({@code url}, {@code method}) are supplied to the constructor.
     * All optional parameters can be set via fluent setter methods. Call {@link #build()} to
     * obtain an immutable {@link HttpRequest} instance.
     */
    public static final class Builder {

        // Required
        private final String url;
        private final HttpMethod method;

        // Optional — with sensible defaults
        private final Map<String, String> headers = new HashMap<>();
        private final Map<String, String> queryParams = new HashMap<>();
        private String body = null;
        private Duration timeout = Duration.ofSeconds(30);
        private boolean followRedirects = true;

        /**
         * Initialises the builder with the two required fields.
         *
         * @param url    the target URL (must not be null or blank)
         * @param method the HTTP method (must not be null)
         * @throws IllegalArgumentException if {@code url} is null/blank or {@code method} is null
         */
        public Builder(String url, HttpMethod method) {
            if (url == null || url.isBlank()) {
                throw new IllegalArgumentException("URL must not be null or blank");
            }
            this.url = url;
            this.method = Objects.requireNonNull(method, "HTTP method must not be null");
        }

        /**
         * Adds a request header. Calling multiple times with the same name overwrites the value.
         *
         * @param name  header name (case-insensitive by convention)
         * @param value header value
         * @return this builder (fluent)
         */
        public Builder header(String name, String value) {
            Objects.requireNonNull(name, "header name must not be null");
            Objects.requireNonNull(value, "header value must not be null");
            headers.put(name, value);
            return this;
        }

        /**
         * Adds a URL query parameter.
         *
         * @param name  parameter name
         * @param value parameter value
         * @return this builder (fluent)
         */
        public Builder queryParam(String name, String value) {
            Objects.requireNonNull(name, "query param name must not be null");
            Objects.requireNonNull(value, "query param value must not be null");
            queryParams.put(name, value);
            return this;
        }

        /**
         * Sets the request body. Only valid for methods that allow a body
         * (POST, PUT, PATCH); {@link #build()} will throw if a body is set for other methods.
         *
         * @param body the request payload
         * @return this builder (fluent)
         */
        public Builder body(String body) {
            this.body = body;
            return this;
        }

        /**
         * Overrides the default 30-second request timeout.
         *
         * @param timeout the timeout duration (must be positive)
         * @return this builder (fluent)
         * @throws IllegalArgumentException if {@code timeout} is null, zero, or negative
         */
        public Builder timeout(Duration timeout) {
            Objects.requireNonNull(timeout, "timeout must not be null");
            if (timeout.isNegative() || timeout.isZero()) {
                throw new IllegalArgumentException("timeout must be a positive duration");
            }
            this.timeout = timeout;
            return this;
        }

        /**
         * Configures whether HTTP redirects should be followed automatically.
         *
         * @param followRedirects {@code true} to follow redirects (default), {@code false} to halt
         * @return this builder (fluent)
         */
        public Builder followRedirects(boolean followRedirects) {
            this.followRedirects = followRedirects;
            return this;
        }

        /**
         * Constructs and returns an immutable {@link HttpRequest}.
         *
         * @return a fully configured {@code HttpRequest}
         * @throws IllegalStateException if a request body is set for a method that does not support one
         */
        public HttpRequest build() {
            if (body != null && !method.allowsBody()) {
                throw new IllegalStateException(
                        "A request body is not allowed for HTTP %s requests".formatted(method));
            }
            return new HttpRequest(this);
        }
    }
}
