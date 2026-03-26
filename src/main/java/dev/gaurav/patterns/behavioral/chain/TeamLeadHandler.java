package dev.gaurav.patterns.behavioral.chain;

import java.math.BigDecimal;

/** Approves expenses up to $500. */
public final class TeamLeadHandler extends ExpenseHandler {

    private static final BigDecimal LIMIT = new BigDecimal("500.00");

    @Override
    public ApprovalResult handle(ExpenseRequest request) {
        if (request.amount().compareTo(LIMIT) <= 0) {
            return ApprovalResult.approved(roleName(),
                    "Approved $%.2f for '%s'".formatted(request.amount(), request.description()));
        }
        return passToNext(request);
    }

    @Override
    public BigDecimal approvalLimit() {
        return LIMIT;
    }

    @Override
    public String roleName() {
        return "Team Lead";
    }
}
