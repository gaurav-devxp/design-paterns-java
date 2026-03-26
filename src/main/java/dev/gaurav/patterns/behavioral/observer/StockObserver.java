package dev.gaurav.patterns.behavioral.observer;

import java.math.BigDecimal;

/**
 * Observer interface in the Observer pattern.
 *
 * <p><b>Pattern:</b> Observer (also known as Publish-Subscribe, Dependents, Listener)
 *
 * <p><b>Intent:</b> Define a one-to-many dependency between objects so that when one object
 * changes state, all its dependents are notified and updated automatically.
 *
 * <p><b>Problem it solves:</b> A stock market data feed updates prices frequently. Multiple
 * independent consumers — a portfolio tracker, a price-alert service, an audit logger, and a
 * dashboard — all need to react to price changes. Without Observer, the {@link Stock} would
 * need direct references to every consumer; adding a new consumer requires modifying the stock.
 * Observer decouples the stock (subject) from its consumers (observers) completely.
 *
 * <p><b>Java context:</b> This pattern underpins Java's {@link java.util.Observer} (deprecated),
 * event listeners, reactive streams ({@code Flow.Subscriber}), and frameworks like Spring's
 * application events. Understanding the raw pattern makes these APIs easier to reason about.
 *
 * <p><b>When to use:</b>
 * <ul>
 *   <li>A change to one object requires changing others, and you don't know how many objects
 *       need to change</li>
 *   <li>An object should be able to notify other objects without making assumptions about them</li>
 * </ul>
 *
 * <p><b>Trade-offs:</b>
 * <ul>
 *   <li>Unexpected updates — observers may not know why they were notified</li>
 *   <li>Cascading updates — one notification can trigger a chain of updates</li>
 *   <li>Memory leaks — failing to unsubscribe keeps observers (and their references) alive</li>
 * </ul>
 */
public interface StockObserver {

    /**
     * Called by the subject when the stock price changes.
     *
     * @param ticker   the stock ticker symbol (e.g., "AAPL")
     * @param oldPrice the previous price
     * @param newPrice the updated price
     */
    void onPriceChanged(String ticker, BigDecimal oldPrice, BigDecimal newPrice);
}
