package dev.gaurav.patterns.structural.adapter;

import java.util.UUID;

/**
 * Adaptee — the legacy payment gateway with an incompatible interface.
 *
 * <p>This class represents third-party or legacy code that cannot be modified.
 * Its interface differs from {@link PaymentProcessor} in several ways:
 * <ul>
 *   <li>Amount is expressed as an integer number of <em>cents</em> rather than a {@link java.math.BigDecimal}</li>
 *   <li>Parameters are in a different order (merchant ID comes first)</li>
 *   <li>Returns a raw integer status code instead of a rich result object</li>
 *   <li>Uses a proprietary {@code voidTransaction} method instead of {@code refund}</li>
 * </ul>
 *
 * <p>The {@link LegacyPaymentAdapter} bridges the gap between this class and
 * the modern {@link PaymentProcessor} interface.
 */
public class LegacyPaymentGateway {

    private static final int SUCCESS = 0;
    private static final int FAILURE = 1;

    private final String merchantId;

    /**
     * @param merchantId the merchant identifier registered with the legacy gateway
     */
    public LegacyPaymentGateway(String merchantId) {
        if (merchantId == null || merchantId.isBlank()) {
            throw new IllegalArgumentException("merchantId must not be null or blank");
        }
        this.merchantId = merchantId;
    }

    /**
     * Executes a payment transaction.
     *
     * @param merchantId    the merchant identifier (must match this gateway's merchant)
     * @param amountInCents the amount to charge, expressed in the smallest currency unit
     * @param currencyCode  ISO 4217 currency code
     * @param outTxnId      a single-element array used as an output parameter for the txn ID
     * @return {@code 0} on success, {@code 1} on failure
     */
    public int executeTransaction(String merchantId, long amountInCents,
                                  String currencyCode, String[] outTxnId) {
        if (!this.merchantId.equals(merchantId) || amountInCents <= 0) {
            return FAILURE;
        }
        outTxnId[0] = "LEGACY-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        System.out.printf("[LegacyGateway] Charged %d %s (txn=%s)%n",
                amountInCents, currencyCode, outTxnId[0]);
        return SUCCESS;
    }

    /**
     * Voids (fully refunds) a previously executed transaction.
     *
     * @param transactionId the legacy transaction identifier
     * @param amountInCents the amount to void in cents
     * @return {@code 0} on success, {@code 1} on failure
     */
    public int voidTransaction(String transactionId, long amountInCents) {
        if (transactionId == null || transactionId.isBlank() || amountInCents <= 0) {
            return FAILURE;
        }
        System.out.printf("[LegacyGateway] Voided %d cents for txn %s%n",
                amountInCents, transactionId);
        return SUCCESS;
    }

    public String getMerchantId() {
        return merchantId;
    }
}
