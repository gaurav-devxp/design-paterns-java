package dev.gaurav.patterns.behavioral.chain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit and integration tests for the Chain of Responsibility pattern: expense approval chain.
 */
@DisplayName("Chain of Responsibility: Expense Approval Chain")
class ExpenseApprovalChainTest {

    private ExpenseHandler chain;
    private TeamLeadHandler teamLead;
    private ManagerHandler manager;
    private DirectorHandler director;
    private CeoHandler ceo;

    @BeforeEach
    void setUp() {
        teamLead = new TeamLeadHandler();
        manager  = new ManagerHandler();
        director = new DirectorHandler();
        ceo      = new CeoHandler();

        // Build the chain: teamLead → manager → director → ceo
        teamLead.setNext(manager).setNext(director).setNext(ceo);
        chain = teamLead;
    }

    // -------------------------------------------------------------------------
    // Each handler approves within its own limit
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("Handler thresholds")
    class HandlerThresholds {

        @Test
        @DisplayName("Team Lead approves amounts up to $500")
        void teamLead_approvesUpToFiveHundred() {
            ApprovalResult result = chain.handle(expense("250.00"));

            assertAll(
                    () -> assertTrue(result.isApproved()),
                    () -> assertEquals("Team Lead", result.approvedBy())
            );
        }

        @Test
        @DisplayName("Team Lead approves exactly $500")
        void teamLead_approvesExactly500() {
            ApprovalResult result = chain.handle(expense("500.00"));

            assertAll(
                    () -> assertTrue(result.isApproved()),
                    () -> assertEquals("Team Lead", result.approvedBy())
            );
        }

        @Test
        @DisplayName("Manager approves $501 — passes through Team Lead")
        void manager_approvesAmountAboveTeamLeadLimit() {
            ApprovalResult result = chain.handle(expense("501.00"));

            assertAll(
                    () -> assertTrue(result.isApproved()),
                    () -> assertEquals("Manager", result.approvedBy())
            );
        }

        @Test
        @DisplayName("Manager approves exactly $2,000")
        void manager_approvesExactly2000() {
            ApprovalResult result = chain.handle(expense("2000.00"));

            assertAll(
                    () -> assertTrue(result.isApproved()),
                    () -> assertEquals("Manager", result.approvedBy())
            );
        }

        @Test
        @DisplayName("Director approves $2,001 — passes through Team Lead and Manager")
        void director_approvesAmountAboveManagerLimit() {
            ApprovalResult result = chain.handle(expense("2001.00"));

            assertAll(
                    () -> assertTrue(result.isApproved()),
                    () -> assertEquals("Director", result.approvedBy())
            );
        }

        @Test
        @DisplayName("Director approves exactly $10,000")
        void director_approvesExactly10000() {
            ApprovalResult result = chain.handle(expense("10000.00"));
            assertEquals("Director", result.approvedBy());
        }

        @Test
        @DisplayName("CEO approves amounts exceeding Director's limit")
        void ceo_approvesLargeExpenses() {
            ApprovalResult result = chain.handle(expense("50000.00"));

            assertAll(
                    () -> assertTrue(result.isApproved()),
                    () -> assertEquals("CEO", result.approvedBy())
            );
        }
    }

    // -------------------------------------------------------------------------
    // Escalation when no handler covers the request
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("Escalation — incomplete chain")
    class Escalation {

        @Test
        @DisplayName("Request is escalated when the chain has no handler that can approve it")
        void request_isEscalatedWhenNoHandlerCovers() {
            // Chain without CEO
            ExpenseHandler shortChain = new TeamLeadHandler();
            shortChain.setNext(new ManagerHandler()).setNext(new DirectorHandler());

            ApprovalResult result = shortChain.handle(expense("50000.00"));

            assertAll(
                    () -> assertEquals(ApprovalStatus.ESCALATED, result.status()),
                    () -> assertFalse(result.isApproved())
            );
        }

        @Test
        @DisplayName("Single-handler chain escalates requests above its limit")
        void singleHandler_escalatesLargeRequests() {
            ExpenseHandler solo = new TeamLeadHandler(); // no next set

            ApprovalResult result = solo.handle(expense("1000.00"));

            assertEquals(ApprovalStatus.ESCALATED, result.status());
        }
    }

    // -------------------------------------------------------------------------
    // ExpenseRequest guard clauses
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("ExpenseRequest validation")
    class RequestValidation {

        @Test
        @DisplayName("Throws NullPointerException for null requester")
        void request_throwsForNullRequester() {
            assertThrows(NullPointerException.class,
                    () -> new ExpenseRequest(null, "Conference", new BigDecimal("100")));
        }

        @Test
        @DisplayName("Throws IllegalArgumentException for zero amount")
        void request_throwsForZeroAmount() {
            assertThrows(IllegalArgumentException.class,
                    () -> new ExpenseRequest("Alice", "Travel", BigDecimal.ZERO));
        }

        @Test
        @DisplayName("Throws IllegalArgumentException for negative amount")
        void request_throwsForNegativeAmount() {
            assertThrows(IllegalArgumentException.class,
                    () -> new ExpenseRequest("Alice", "Travel", new BigDecimal("-50")));
        }
    }

    // -------------------------------------------------------------------------
    // Integration — full chain walk
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("Full chain: $1 approved by Team Lead without reaching other handlers")
    void fullChain_smallRequest_stopsAtFirstHandler() {
        ApprovalResult result = chain.handle(new ExpenseRequest("Bob", "Coffee", new BigDecimal("4.50")));

        assertAll(
                () -> assertTrue(result.isApproved()),
                () -> assertEquals("Team Lead", result.approvedBy()),
                () -> assertTrue(result.message().contains("4.50"))
        );
    }

    // -------------------------------------------------------------------------
    // Helpers
    // -------------------------------------------------------------------------

    private ExpenseRequest expense(String amount) {
        return new ExpenseRequest("Alice", "Business expense", new BigDecimal(amount));
    }
}
