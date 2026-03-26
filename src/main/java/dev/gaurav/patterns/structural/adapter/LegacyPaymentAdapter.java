package dev.gaurav.patterns.structural.adapter;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/**
 * Object Adapter that makes {@link LegacyPaymentGateway} conform to the {@link PaymentProcessor} interface.
 *
 * <p><b>Pattern:</b> Adapter (Object Adapter variant)
 *
 * <p>This class wraps an instance of the legacy adaptee and translates every call:
 * <ul>
 *   <li>{@link BigDecimal} amount → long cents (multiply by 100, round half-up)</li>
 *   <li>Merchant ID forwarded from the wrapped gateway's configuration</li>
 *   <li>Integer return code → {@link PaymentResult} rich result object</li>
 *   <li>{@code refund} → {@code voidTransaction} on the legacy gateway</li>
 * </ul>
 *
 * <p>The client only knows about {@link PaymentProcessor}. The legacy gateway is an
 * implementation detail hidden behind this adapter. Swapping to a new gateway requires
 * only a new adapter — the client code is untouched.
 */
public class LegacyPaymentAdapter implements PaymentProcessor {

    private static final int LEGACY_SUCCESS = 0;
    private static final BigDecimal CENTS_PER_UNIT = BigDecimal.valueOf(100);

    private final LegacyPaymentGateway gateway;

    /**
     * @param gateway the legacy gateway to adapt (must not be null)
     */
    public LegacyPaymentAdapter(LegacyPaymentGateway gateway) {
        this.gateway = Objects.requireNonNull(gateway, "gateway must not be null");
    }

    @Override
    public PaymentResult processPayment(BigDecimal amount, String currency) {
        Objects.requireNonNull(amount, "amount must not be null");
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("amount must be positive");
        }
        if (currency == null || currency.isBlank()) {
            throw new IllegalArgumentException("currency must not be blank");
        }

        long amountInCents = toCents(amount);
        String[] txnIdHolder = new String[1];

        int status = gateway.executeTransaction(
                gateway.getMerchantId(), amountInCents, currency.toUpperCase(), txnIdHolder);

        return status == LEGACY_SUCCESS
                ? PaymentResult.success(txnIdHolder[0])
                : PaymentResult.failure("Legacy gateway rejected the transaction");
    }

    @Override
    public PaymentResult refund(String transactionId, BigDecimal amount) {
        Objects.requireNonNull(transactionId, "transactionId must not be null");
        Objects.requireNonNull(amount, "amount must not be null");
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("refund amount must be positive");
        }

        long amountInCents = toCents(amount);
        int status = gateway.voidTransaction(transactionId, amountInCents);

        return status == LEGACY_SUCCESS
                ? PaymentResult.success(transactionId)
                : PaymentResult.failure("Legacy gateway rejected the refund for txn: " + transactionId);
    }

    private long toCents(BigDecimal amount) {
        return amount.multiply(CENTS_PER_UNIT)
                     .setScale(0, RoundingMode.HALF_UP)
                     .longValueExact();
    }
}
