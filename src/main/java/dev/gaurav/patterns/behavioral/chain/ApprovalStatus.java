package dev.gaurav.patterns.behavioral.chain;

/** The outcome of an expense approval decision. */
public enum ApprovalStatus {
    /** The request was approved by a handler in the chain. */
    APPROVED,
    /** No handler in the chain had the authority to approve the request. */
    ESCALATED,
    /** A handler explicitly rejected the request (e.g., duplicate submission). */
    REJECTED
}
