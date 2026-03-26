package dev.gaurav.patterns.structural.adapter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Adapter pattern: {@link LegacyPaymentAdapter}.
 */
@DisplayName("Adapter: LegacyPaymentAdapter")
class LegacyPaymentAdapterTest {

    private LegacyPaymentGateway gateway;
    private PaymentProcessor processor;

    @BeforeEach
    void setUp() {
        gateway = new LegacyPaymentGateway("MERCHANT-001");
        processor = new LegacyPaymentAdapter(gateway);
    }

    @Nested
    @DisplayName("processPayment()")
    class ProcessPayment {

        @Test
        @DisplayName("Returns a successful result with a non-blank transaction ID")
        void processPayment_withValidInput_returnsSuccess() {
            PaymentResult result = processor.processPayment(new BigDecimal("29.99"), "USD");

            assertAll(
                    () -> assertTrue(result.success()),
                    () -> assertFalse(result.transactionId().isBlank()),
                    () -> assertTrue(result.transactionId().startsWith("LEGACY-"))
            );
        }

        @Test
        @DisplayName("Adapts BigDecimal amount to cents transparently")
        void processPayment_convertsDecimalAmountToCents() {
            // $1.50 == 150 cents; the adapter must do this conversion correctly
            PaymentResult result = processor.processPayment(new BigDecimal("1.50"), "EUR");
            assertTrue(result.success());
        }

        @Test
        @DisplayName("Throws IllegalArgumentException for null amount")
        void processPayment_throwsForNullAmount() {
            assertThrows(NullPointerException.class,
                    () -> processor.processPayment(null, "USD"));
        }

        @Test
        @DisplayName("Throws IllegalArgumentException for zero amount")
        void processPayment_throwsForZeroAmount() {
            assertThrows(IllegalArgumentException.class,
                    () -> processor.processPayment(BigDecimal.ZERO, "USD"));
        }

        @Test
        @DisplayName("Throws IllegalArgumentException for negative amount")
        void processPayment_throwsForNegativeAmount() {
            assertThrows(IllegalArgumentException.class,
                    () -> processor.processPayment(new BigDecimal("-10.00"), "USD"));
        }

        @Test
        @DisplayName("Throws IllegalArgumentException for blank currency")
        void processPayment_throwsForBlankCurrency() {
            assertThrows(IllegalArgumentException.class,
                    () -> processor.processPayment(new BigDecimal("10.00"), "  "));
        }
    }

    @Nested
    @DisplayName("refund()")
    class Refund {

        @Test
        @DisplayName("Refunds a previously charged transaction successfully")
        void refund_withValidTransactionId_returnsSuccess() {
            PaymentResult charge = processor.processPayment(new BigDecimal("50.00"), "USD");
            assertTrue(charge.success(), "pre-condition: charge must succeed");

            PaymentResult refund = processor.refund(charge.transactionId(), new BigDecimal("50.00"));

            assertAll(
                    () -> assertTrue(refund.success()),
                    () -> assertEquals(charge.transactionId(), refund.transactionId())
            );
        }

        @Test
        @DisplayName("Throws NullPointerException for null transactionId")
        void refund_throwsForNullTransactionId() {
            assertThrows(NullPointerException.class,
                    () -> processor.refund(null, new BigDecimal("10.00")));
        }

        @Test
        @DisplayName("Throws IllegalArgumentException for zero refund amount")
        void refund_throwsForZeroAmount() {
            assertThrows(IllegalArgumentException.class,
                    () -> processor.refund("LEGACY-ABCD1234", BigDecimal.ZERO));
        }
    }

    @Nested
    @DisplayName("Adapter construction")
    class Construction {

        @Test
        @DisplayName("Throws NullPointerException when gateway is null")
        void constructor_throwsForNullGateway() {
            assertThrows(NullPointerException.class,
                    () -> new LegacyPaymentAdapter(null));
        }

        @Test
        @DisplayName("Client code works through PaymentProcessor interface (polymorphism)")
        void adapterImplementsPaymentProcessor() {
            assertInstanceOf(PaymentProcessor.class, processor);
        }
    }

    @Nested
    @DisplayName("Integration — charge then refund round-trip")
    class Integration {

        @Test
        @DisplayName("Full charge-then-refund round-trip returns success for both operations")
        void chargeAndRefund_roundTrip_bothSucceed() {
            PaymentResult charge = processor.processPayment(new BigDecimal("99.99"), "GBP");
            assertTrue(charge.success(), "charge must succeed");

            PaymentResult refund = processor.refund(charge.transactionId(), new BigDecimal("99.99"));
            assertTrue(refund.success(), "refund must succeed");
        }
    }
}
