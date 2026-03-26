package dev.gaurav.patterns.behavioral.interpreter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit and integration tests for the Interpreter pattern: boolean expression evaluator.
 */
@DisplayName("Interpreter: Boolean expression evaluator")
class BooleanExpressionTest {

    private Context context;

    @BeforeEach
    void setUp() {
        context = new Context();
        context.set("isAdmin",  true);
        context.set("isActive", true);
        context.set("isOwner",  false);
        context.set("isBanned", false);
    }

    // -------------------------------------------------------------------------
    // Terminal expressions
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("Terminal expressions")
    class TerminalExpressions {

        @Test
        @DisplayName("VariableExpression returns the value bound in the context")
        void variable_returnsContextValue() {
            assertAll(
                    () -> assertTrue(new VariableExpression("isAdmin").interpret(context)),
                    () -> assertFalse(new VariableExpression("isOwner").interpret(context))
            );
        }

        @Test
        @DisplayName("VariableExpression lookup is case-insensitive")
        void variable_lookupCaseInsensitive() {
            assertTrue(new VariableExpression("ISADMIN").interpret(context));
        }

        @Test
        @DisplayName("VariableExpression throws for undefined variable")
        void variable_throwsForUndefined() {
            assertThrows(IllegalArgumentException.class,
                    () -> new VariableExpression("undefined").interpret(context));
        }

        @Test
        @DisplayName("LiteralExpression(true) always returns true")
        void literal_trueAlwaysTrue() {
            assertTrue(new LiteralExpression(true).interpret(context));
        }

        @Test
        @DisplayName("LiteralExpression(false) always returns false")
        void literal_falseAlwaysFalse() {
            assertFalse(new LiteralExpression(false).interpret(context));
        }
    }

    // -------------------------------------------------------------------------
    // Non-terminal expressions
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("Non-terminal: AndExpression")
    class AndTests {

        @Test
        @DisplayName("true AND true = true")
        void and_trueAndTrue_isTrue() {
            Expression expr = new AndExpression(
                    new VariableExpression("isAdmin"),
                    new VariableExpression("isActive"));
            assertTrue(expr.interpret(context));
        }

        @Test
        @DisplayName("true AND false = false")
        void and_trueAndFalse_isFalse() {
            Expression expr = new AndExpression(
                    new VariableExpression("isAdmin"),
                    new VariableExpression("isOwner"));
            assertFalse(expr.interpret(context));
        }

        @Test
        @DisplayName("false AND true = false")
        void and_falseAndTrue_isFalse() {
            Expression expr = new AndExpression(
                    new VariableExpression("isOwner"),
                    new VariableExpression("isAdmin"));
            assertFalse(expr.interpret(context));
        }

        @Test
        @DisplayName("false AND false = false")
        void and_falseAndFalse_isFalse() {
            Expression expr = new AndExpression(
                    new VariableExpression("isOwner"),
                    new VariableExpression("isBanned"));
            assertFalse(expr.interpret(context));
        }
    }

    @Nested
    @DisplayName("Non-terminal: OrExpression")
    class OrTests {

        @Test
        @DisplayName("true OR false = true")
        void or_trueOrFalse_isTrue() {
            Expression expr = new OrExpression(
                    new VariableExpression("isAdmin"),
                    new VariableExpression("isOwner"));
            assertTrue(expr.interpret(context));
        }

        @Test
        @DisplayName("false OR false = false")
        void or_falseOrFalse_isFalse() {
            Expression expr = new OrExpression(
                    new VariableExpression("isOwner"),
                    new VariableExpression("isBanned"));
            assertFalse(expr.interpret(context));
        }
    }

    @Nested
    @DisplayName("Non-terminal: NotExpression")
    class NotTests {

        @Test
        @DisplayName("NOT true = false")
        void not_trueIsFalse() {
            Expression expr = new NotExpression(new VariableExpression("isAdmin"));
            assertFalse(expr.interpret(context));
        }

        @Test
        @DisplayName("NOT false = true")
        void not_falseIsTrue() {
            Expression expr = new NotExpression(new VariableExpression("isBanned"));
            assertTrue(expr.interpret(context));
        }
    }

    // -------------------------------------------------------------------------
    // Composed / nested expressions
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("Composed expressions (AST)")
    class ComposedExpressions {

        @Test
        @DisplayName("(isAdmin AND isActive) OR isOwner = true (via admin+active branch)")
        void composed_adminActiveOrOwner_trueViaAdminPath() {
            // isAdmin=true, isActive=true, isOwner=false  →  true
            Expression expr = new OrExpression(
                    new AndExpression(
                            new VariableExpression("isAdmin"),
                            new VariableExpression("isActive")),
                    new VariableExpression("isOwner"));
            assertTrue(expr.interpret(context));
        }

        @Test
        @DisplayName("(isAdmin AND isActive) OR isOwner = true via owner path")
        void composed_adminActiveOrOwner_trueViaOwnerPath() {
            context.set("isAdmin", false);
            context.set("isActive", false);
            context.set("isOwner", true);
            Expression expr = new OrExpression(
                    new AndExpression(
                            new VariableExpression("isAdmin"),
                            new VariableExpression("isActive")),
                    new VariableExpression("isOwner"));
            assertTrue(expr.interpret(context));
        }

        @Test
        @DisplayName("isAdmin AND NOT isBanned = true")
        void composed_adminAndNotBanned_isTrue() {
            Expression expr = new AndExpression(
                    new VariableExpression("isAdmin"),
                    new NotExpression(new VariableExpression("isBanned")));
            assertTrue(expr.interpret(context));
        }

        @Test
        @DisplayName("isAdmin AND NOT isBanned = false when user is banned")
        void composed_adminAndNotBanned_isFalseWhenBanned() {
            context.set("isBanned", true);
            Expression expr = new AndExpression(
                    new VariableExpression("isAdmin"),
                    new NotExpression(new VariableExpression("isBanned")));
            assertFalse(expr.interpret(context));
        }

        @Test
        @DisplayName("NOT (isOwner OR isBanned) = true (both false)")
        void composed_notOwnerOrBanned_trueWhenBothFalse() {
            Expression expr = new NotExpression(
                    new OrExpression(
                            new VariableExpression("isOwner"),
                            new VariableExpression("isBanned")));
            assertTrue(expr.interpret(context));
        }

        @Test
        @DisplayName("Literal combined with variable: false AND isAdmin = false")
        void composed_literalFalseAndVariable_isFalse() {
            Expression expr = new AndExpression(
                    new LiteralExpression(false),
                    new VariableExpression("isAdmin"));
            assertFalse(expr.interpret(context));
        }
    }

    // -------------------------------------------------------------------------
    // toString
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("Expression toString() describes the AST structure")
    void toString_describesStructure() {
        Expression expr = new AndExpression(
                new VariableExpression("isAdmin"),
                new NotExpression(new VariableExpression("isBanned")));

        String desc = expr.toString();
        assertAll(
                () -> assertTrue(desc.contains("isAdmin")),
                () -> assertTrue(desc.contains("AND")),
                () -> assertTrue(desc.contains("NOT")),
                () -> assertTrue(desc.contains("isBanned"))
        );
    }

    // -------------------------------------------------------------------------
    // Guard clauses
    // -------------------------------------------------------------------------

    @Nested
    @DisplayName("Guard clauses")
    class GuardClauses {

        @Test
        @DisplayName("AndExpression throws NullPointerException for null left operand")
        void and_throwsForNullLeft() {
            assertThrows(NullPointerException.class,
                    () -> new AndExpression(null, new LiteralExpression(true)));
        }

        @Test
        @DisplayName("NotExpression throws NullPointerException for null operand")
        void not_throwsForNullOperand() {
            assertThrows(NullPointerException.class,
                    () -> new NotExpression(null));
        }

        @Test
        @DisplayName("Context.set() throws NullPointerException for null name")
        void context_throwsForNullName() {
            assertThrows(NullPointerException.class, () -> context.set(null, true));
        }
    }
}
