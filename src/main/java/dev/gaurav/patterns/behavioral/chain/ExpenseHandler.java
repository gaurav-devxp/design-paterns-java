package dev.gaurav.patterns.behavioral.chain;

import java.math.BigDecimal;
import java.util.Optional;

/**
 * Abstract Handler in the Chain of Responsibility pattern.
 *
 * <p><b>Pattern:</b> Chain of Responsibility
 *
 * <p><b>Intent:</b> Avoid coupling the sender of a request to its receiver by giving more than
 * one object a chance to handle the request. Chain the receiving objects and pass the request
 * along the chain until an object handles it.
 *
 * <p><b>Problem it solves:</b> An expense reimbursement system has multiple approval tiers:
 * a team lead approves small amounts, a manager approves larger amounts, a director approves
 * even larger, and the CEO approves anything else. Without Chain of Responsibility the submitter
 * must know which approver to contact, and adding a new tier requires changing the submitter.
 * With CoR, the submitter sends the request to the first link; each handler decides to process
 * it or pass it on — the submitter is completely decoupled from the approval hierarchy.
 *
 * <p><b>When to use:</b>
 * <ul>
 *   <li>More than one object may handle a request, and the handler isn't known a priori</li>
 *   <li>You want to issue a request to one of several objects without specifying the receiver explicitly</li>
 *   <li>The set of objects that can handle a request should be specified dynamically</li>
 * </ul>
 *
 * <p><b>Trade-offs:</b>
 * <ul>
 *   <li>Receipt is not guaranteed — if the chain is misconfigured no handler may process the request</li>
 *   <li>Debugging is harder because the flow is implicit and distributed across handlers</li>
 * </ul>
 *
 * <p>Concrete handlers: {@link TeamLeadHandler}, {@link ManagerHandler},
 * {@link DirectorHandler}, {@link CeoHandler}.
 */
public abstract class ExpenseHandler {

    private ExpenseHandler next;

    /**
     * Sets the next handler in the chain and returns it to allow fluent chaining:
     * <pre>{@code
     * teamLead.setNext(manager).setNext(director).setNext(ceo);
     * }</pre>
     *
     * @param next the handler to delegate to when this one cannot process the request
     * @return {@code next} (for fluent chaining)
     */
    public ExpenseHandler setNext(ExpenseHandler next) {
        this.next = next;
        return next;
    }

    /**
     * Processes the expense request. Concrete handlers call {@link #passToNext(ExpenseRequest)}
     * when the request exceeds their approval limit.
     *
     * @param request the expense to evaluate
     * @return the approval result — never {@code null}
     */
    public abstract ApprovalResult handle(ExpenseRequest request);

    /**
     * The approval limit for this handler. Requests with {@code amount ≤ limit} are handled here;
     * larger amounts are passed to the next handler.
     *
     * @return maximum approvable amount (inclusive)
     */
    public abstract BigDecimal approvalLimit();

    /**
     * The human-readable role name of this handler (e.g., "Team Lead").
     *
     * @return role name
     */
    public abstract String roleName();

    /**
     * Forwards the request to the next handler in the chain, or returns an
     * {@link ApprovalStatus#ESCALATED escalated} result if this is the last handler.
     *
     * @param request the request to pass on
     * @return the result from the next handler, or an escalated result
     */
    protected ApprovalResult passToNext(ExpenseRequest request) {
        if (next != null) {
            return next.handle(request);
        }
        return ApprovalResult.escalated();
    }

    /** Returns the next handler, if any. Exposed for testing. */
    public Optional<ExpenseHandler> getNext() {
        return Optional.ofNullable(next);
    }
}
