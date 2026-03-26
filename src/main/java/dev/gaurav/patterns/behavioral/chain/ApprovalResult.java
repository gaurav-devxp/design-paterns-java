package dev.gaurav.patterns.behavioral.chain;

/**
 * The outcome of processing an expense through the approval chain.
 *
 * @param status      the final decision
 * @param approvedBy  the name of the handler that made the decision (empty if escalated)
 * @param message     a human-readable explanation
 */
public record ApprovalResult(ApprovalStatus status, String approvedBy, String message) {

    public static ApprovalResult approved(String approvedBy, String message) {
        return new ApprovalResult(ApprovalStatus.APPROVED, approvedBy, message);
    }

    public static ApprovalResult escalated() {
        return new ApprovalResult(ApprovalStatus.ESCALATED, "",
                "Amount exceeds all approval limits — requires board sign-off");
    }

    public static ApprovalResult rejected(String approvedBy, String reason) {
        return new ApprovalResult(ApprovalStatus.REJECTED, approvedBy, reason);
    }

    public boolean isApproved() {
        return status == ApprovalStatus.APPROVED;
    }
}
