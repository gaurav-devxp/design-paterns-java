package dev.gaurav.patterns.behavioral.chain;

import java.math.BigDecimal;

/**
 * The final handler in the chain — the CEO approves any amount.
 * If even the CEO cannot approve (chain is misconfigured with no CEO), the request is escalated.
 */
public final class CeoHandler extends ExpenseHandler {

    private static final BigDecimal LIMIT = new BigDecimal("999999999.99");

    @Override
    public ApprovalResult handle(ExpenseRequest request) {
        return ApprovalResult.approved(roleName(),
                "CEO approved $%.2f for '%s'".formatted(request.amount(), request.description()));
    }

    @Override
    public BigDecimal approvalLimit() {
        return LIMIT;
    }

    @Override
    public String roleName() {
        return "CEO";
    }
}
