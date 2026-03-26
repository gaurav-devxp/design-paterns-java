package dev.gaurav.patterns.behavioral.observer;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Concrete Observer — fires an alert when a stock price crosses a configured threshold.
 */
public final class PriceAlertObserver implements StockObserver {

    private final String name;
    private final BigDecimal threshold;
    private final List<String> alerts = new ArrayList<>();

    /**
     * @param name      a label for this alert (e.g., "High-price alert")
     * @param threshold the price level that triggers an alert
     */
    public PriceAlertObserver(String name, BigDecimal threshold) {
        this.name = Objects.requireNonNull(name, "name must not be null");
        this.threshold = Objects.requireNonNull(threshold, "threshold must not be null");
    }

    @Override
    public void onPriceChanged(String ticker, BigDecimal oldPrice, BigDecimal newPrice) {
        if (newPrice.compareTo(threshold) >= 0 && oldPrice.compareTo(threshold) < 0) {
            String alert = "[ALERT:%s] %s crossed $%.2f (now $%.2f)".formatted(
                    name, ticker, threshold, newPrice);
            System.out.println(alert);
            alerts.add(alert);
        }
    }

    /** @return all alerts fired so far */
    public List<String> getAlerts() {
        return Collections.unmodifiableList(alerts);
    }

    public int alertCount() { return alerts.size(); }
}
