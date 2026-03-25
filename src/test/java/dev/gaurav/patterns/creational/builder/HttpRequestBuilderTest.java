package dev.gaurav.patterns.creational.builder;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Builder pattern implementation: {@link HttpRequest}.
 */
@DisplayName("Builder: HttpRequest.Builder")
class HttpRequestBuilderTest {

    private static final String BASE_URL = "https://api.example.com/v1/users";

    // ── Required fields ───────────────────────────────────────────────────────

    @Nested
    @DisplayName("Required fields and validation")
    class RequiredFieldsTests {

        @Test
        @DisplayName("Builder sets URL correctly")
        void builder_shouldSetUrl() {
            HttpRequest request = new HttpRequest.Builder(BASE_URL, HttpMethod.GET).build();
            assertEquals(BASE_URL, request.getUrl());
        }

        @Test
        @DisplayName("Builder sets HTTP method correctly")
        void builder_shouldSetMethod() {
            HttpRequest request = new HttpRequest.Builder(BASE_URL, HttpMethod.POST).build();
            assertEquals(HttpMethod.POST, request.getMethod());
        }

        @Test
        @DisplayName("Builder throws for null URL")
        void builder_shouldThrowForNullUrl() {
            assertThrows(IllegalArgumentException.class,
                    () -> new HttpRequest.Builder(null, HttpMethod.GET));
        }

        @Test
        @DisplayName("Builder throws for blank URL")
        void builder_shouldThrowForBlankUrl() {
            assertThrows(IllegalArgumentException.class,
                    () -> new HttpRequest.Builder("  ", HttpMethod.GET));
        }

        @Test
        @DisplayName("Builder throws for null HTTP method")
        void builder_shouldThrowForNullMethod() {
            assertThrows(NullPointerException.class,
                    () -> new HttpRequest.Builder(BASE_URL, null));
        }
    }

    // ── Default values ────────────────────────────────────────────────────────

    @Nested
    @DisplayName("Default values")
    class DefaultValueTests {

        @Test
        @DisplayName("Default timeout is 30 seconds")
        void builder_defaultTimeout_shouldBe30Seconds() {
            HttpRequest request = new HttpRequest.Builder(BASE_URL, HttpMethod.GET).build();
            assertEquals(Duration.ofSeconds(30), request.getTimeout());
        }

        @Test
        @DisplayName("Default followRedirects is true")
        void builder_defaultFollowRedirects_shouldBeTrue() {
            HttpRequest request = new HttpRequest.Builder(BASE_URL, HttpMethod.GET).build();
            assertTrue(request.isFollowRedirects());
        }

        @Test
        @DisplayName("Default headers map is empty")
        void builder_defaultHeaders_shouldBeEmpty() {
            HttpRequest request = new HttpRequest.Builder(BASE_URL, HttpMethod.GET).build();
            assertTrue(request.getHeaders().isEmpty());
        }

        @Test
        @DisplayName("Default body is absent")
        void builder_defaultBody_shouldBeAbsent() {
            HttpRequest request = new HttpRequest.Builder(BASE_URL, HttpMethod.GET).build();
            assertTrue(request.getBody().isEmpty());
        }

        @Test
        @DisplayName("Default query params map is empty")
        void builder_defaultQueryParams_shouldBeEmpty() {
            HttpRequest request = new HttpRequest.Builder(BASE_URL, HttpMethod.GET).build();
            assertTrue(request.getQueryParams().isEmpty());
        }
    }

    // ── Fluent builder API ────────────────────────────────────────────────────

    @Nested
    @DisplayName("Fluent builder methods")
    class FluentBuilderTests {

        @Test
        @DisplayName("header() sets individual headers")
        void builder_header_shouldAddHeader() {
            HttpRequest request = new HttpRequest.Builder(BASE_URL, HttpMethod.GET)
                    .header("Authorization", "Bearer token123")
                    .header("Accept", "application/json")
                    .build();

            assertEquals("Bearer token123", request.getHeaders().get("Authorization"));
            assertEquals("application/json", request.getHeaders().get("Accept"));
            assertEquals(2, request.getHeaders().size());
        }

        @Test
        @DisplayName("queryParam() sets query parameters")
        void builder_queryParam_shouldAddParams() {
            HttpRequest request = new HttpRequest.Builder(BASE_URL, HttpMethod.GET)
                    .queryParam("page", "1")
                    .queryParam("size", "20")
                    .build();

            assertEquals("1", request.getQueryParams().get("page"));
            assertEquals("20", request.getQueryParams().get("size"));
        }

        @Test
        @DisplayName("body() sets the request body for POST")
        void builder_body_shouldSetBodyForPost() {
            HttpRequest request = new HttpRequest.Builder(BASE_URL, HttpMethod.POST)
                    .header("Content-Type", "application/json")
                    .body("{\"name\":\"Alice\"}")
                    .build();

            assertTrue(request.getBody().isPresent());
            assertEquals("{\"name\":\"Alice\"}", request.getBody().get());
        }

        @Test
        @DisplayName("timeout() overrides the default 30-second timeout")
        void builder_timeout_shouldOverrideDefault() {
            HttpRequest request = new HttpRequest.Builder(BASE_URL, HttpMethod.GET)
                    .timeout(Duration.ofSeconds(10))
                    .build();

            assertEquals(Duration.ofSeconds(10), request.getTimeout());
        }

        @Test
        @DisplayName("followRedirects(false) disables redirect following")
        void builder_followRedirects_false_shouldDisableRedirects() {
            HttpRequest request = new HttpRequest.Builder(BASE_URL, HttpMethod.GET)
                    .followRedirects(false)
                    .build();

            assertFalse(request.isFollowRedirects());
        }

        @Test
        @DisplayName("All optional fields can be set in a single fluent chain")
        void builder_fullChain_shouldBuildCompleteRequest() {
            HttpRequest request = new HttpRequest.Builder(BASE_URL, HttpMethod.PUT)
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer secret")
                    .queryParam("version", "2")
                    .body("{\"status\":\"active\"}")
                    .timeout(Duration.ofSeconds(15))
                    .followRedirects(false)
                    .build();

            assertEquals(BASE_URL, request.getUrl());
            assertEquals(HttpMethod.PUT, request.getMethod());
            assertEquals(2, request.getHeaders().size());
            assertEquals(1, request.getQueryParams().size());
            assertTrue(request.getBody().isPresent());
            assertEquals(Duration.ofSeconds(15), request.getTimeout());
            assertFalse(request.isFollowRedirects());
        }
    }

    // ── Immutability ──────────────────────────────────────────────────────────

    @Nested
    @DisplayName("Immutability of built request")
    class ImmutabilityTests {

        @Test
        @DisplayName("Headers map returned by getHeaders() is unmodifiable")
        void builtRequest_headers_shouldBeUnmodifiable() {
            HttpRequest request = new HttpRequest.Builder(BASE_URL, HttpMethod.GET)
                    .header("X-Key", "value")
                    .build();

            assertThrows(UnsupportedOperationException.class,
                    () -> request.getHeaders().put("X-New", "hack"));
        }

        @Test
        @DisplayName("Query params map returned by getQueryParams() is unmodifiable")
        void builtRequest_queryParams_shouldBeUnmodifiable() {
            HttpRequest request = new HttpRequest.Builder(BASE_URL, HttpMethod.GET)
                    .queryParam("k", "v")
                    .build();

            assertThrows(UnsupportedOperationException.class,
                    () -> request.getQueryParams().put("injected", "value"));
        }
    }

    // ── Validation ────────────────────────────────────────────────────────────

    @Nested
    @DisplayName("Business rule validation at build time")
    class ValidationTests {

        @Test
        @DisplayName("build() throws for GET request with a body")
        void build_shouldThrowWhenGetRequestHasBody() {
            assertThrows(IllegalStateException.class,
                    () -> new HttpRequest.Builder(BASE_URL, HttpMethod.GET)
                            .body("should not be here")
                            .build());
        }

        @Test
        @DisplayName("build() throws for DELETE request with a body")
        void build_shouldThrowWhenDeleteRequestHasBody() {
            assertThrows(IllegalStateException.class,
                    () -> new HttpRequest.Builder(BASE_URL, HttpMethod.DELETE)
                            .body("should not be here")
                            .build());
        }

        @Test
        @DisplayName("timeout() throws for zero duration")
        void builder_timeout_shouldThrowForZeroDuration() {
            assertThrows(IllegalArgumentException.class,
                    () -> new HttpRequest.Builder(BASE_URL, HttpMethod.GET)
                            .timeout(Duration.ZERO));
        }

        @Test
        @DisplayName("timeout() throws for negative duration")
        void builder_timeout_shouldThrowForNegativeDuration() {
            assertThrows(IllegalArgumentException.class,
                    () -> new HttpRequest.Builder(BASE_URL, HttpMethod.GET)
                            .timeout(Duration.ofSeconds(-5)));
        }

        @Test
        @DisplayName("POST request with body builds successfully")
        void build_shouldSucceedForPostWithBody() {
            assertDoesNotThrow(() -> new HttpRequest.Builder(BASE_URL, HttpMethod.POST)
                    .body("{}")
                    .build());
        }

        @Test
        @DisplayName("PUT request with body builds successfully")
        void build_shouldSucceedForPutWithBody() {
            assertDoesNotThrow(() -> new HttpRequest.Builder(BASE_URL, HttpMethod.PUT)
                    .body("{\"id\":1}")
                    .build());
        }

        @Test
        @DisplayName("PATCH request with body builds successfully")
        void build_shouldSucceedForPatchWithBody() {
            assertDoesNotThrow(() -> new HttpRequest.Builder(BASE_URL, HttpMethod.PATCH)
                    .body("{\"name\":\"Bob\"}")
                    .build());
        }
    }

    // ── HttpMethod ────────────────────────────────────────────────────────────

    @Nested
    @DisplayName("HttpMethod.allowsBody()")
    class HttpMethodTests {

        @Test
        @DisplayName("POST, PUT, PATCH allow a body")
        void allowsBody_shouldBeTrueForPostPutPatch() {
            assertTrue(HttpMethod.POST.allowsBody());
            assertTrue(HttpMethod.PUT.allowsBody());
            assertTrue(HttpMethod.PATCH.allowsBody());
        }

        @Test
        @DisplayName("GET, DELETE, HEAD, OPTIONS do not allow a body")
        void allowsBody_shouldBeFalseForOtherMethods() {
            assertFalse(HttpMethod.GET.allowsBody());
            assertFalse(HttpMethod.DELETE.allowsBody());
            assertFalse(HttpMethod.HEAD.allowsBody());
            assertFalse(HttpMethod.OPTIONS.allowsBody());
        }
    }
}
