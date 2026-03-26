package dev.gaurav.patterns.behavioral.chain;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Immutable value object representing an expense submitted for approval.
 *
 * @param requester   the name of the employee submitting the expense
 * @param description a brief description of what the expense is for
 * @param amount      the monetary amount being claimed (must be positive)
 */
public record ExpenseRequest(String requester, String description, BigDecimal amount) {

    public ExpenseRequest {
        Objects.requireNonNull(requester, "requester must not be null");
        Objects.requireNonNull(description, "description must not be null");
        Objects.requireNonNull(amount, "amount must not be null");
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("amount must be positive");
        }
    }
}
