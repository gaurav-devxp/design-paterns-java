package dev.gaurav.patterns.behavioral.observer;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Concrete Subject — a single stock whose price observers can subscribe to.
 *
 * <p>Maintains a list of {@link StockObserver} instances and notifies all of them
 * whenever the price changes. The stock does not know anything about what the
 * observers do with the notification.
 */
public final class Stock {

    private final String ticker;
    private BigDecimal price;
    private final List<StockObserver> observers = new ArrayList<>();

    /**
     * @param ticker       the stock ticker symbol (must not be null or blank)
     * @param initialPrice the starting price (must be positive)
     */
    public Stock(String ticker, BigDecimal initialPrice) {
        if (ticker == null || ticker.isBlank()) {
            throw new IllegalArgumentException("ticker must not be blank");
        }
        Objects.requireNonNull(initialPrice, "initialPrice must not be null");
        if (initialPrice.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("initialPrice must be positive");
        }
        this.ticker = ticker;
        this.price = initialPrice;
    }

    /**
     * Subscribes an observer to price-change notifications.
     *
     * @param observer the observer to add (must not be null; duplicates are ignored)
     */
    public void subscribe(StockObserver observer) {
        Objects.requireNonNull(observer, "observer must not be null");
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    /**
     * Removes an observer. After this call the observer receives no further notifications.
     *
     * @param observer the observer to remove
     * @return {@code true} if the observer was registered and has been removed
     */
    public boolean unsubscribe(StockObserver observer) {
        return observers.remove(observer);
    }

    /**
     * Updates the stock price. If the new price differs from the current price,
     * all subscribed observers are notified.
     *
     * @param newPrice the updated price (must be positive)
     */
    public void setPrice(BigDecimal newPrice) {
        Objects.requireNonNull(newPrice, "newPrice must not be null");
        if (newPrice.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("newPrice must be positive");
        }
        if (newPrice.compareTo(this.price) != 0) {
            BigDecimal oldPrice = this.price;
            this.price = newPrice;
            notifyObservers(oldPrice, newPrice);
        }
    }

    private void notifyObservers(BigDecimal oldPrice, BigDecimal newPrice) {
        for (StockObserver observer : List.copyOf(observers)) {  // snapshot to allow remove during notify
            observer.onPriceChanged(ticker, oldPrice, newPrice);
        }
    }

    public String getTicker() { return ticker; }
    public BigDecimal getPrice() { return price; }
    public int observerCount() { return observers.size(); }
    public List<StockObserver> getObservers() { return Collections.unmodifiableList(observers); }
}
