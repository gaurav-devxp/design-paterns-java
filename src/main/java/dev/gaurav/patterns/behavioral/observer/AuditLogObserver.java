package dev.gaurav.patterns.behavioral.observer;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Concrete Observer — logs every price change for auditing purposes.
 */
public final class AuditLogObserver implements StockObserver {

    private final List<String> log = new ArrayList<>();

    @Override
    public void onPriceChanged(String ticker, BigDecimal oldPrice, BigDecimal newPrice) {
        BigDecimal change = newPrice.subtract(oldPrice);
        String direction = change.compareTo(BigDecimal.ZERO) > 0 ? "▲" : "▼";
        String entry = "[AUDIT] %s %s $%.2f → $%.2f (Δ $%.2f)".formatted(
                ticker, direction, oldPrice, newPrice, change.abs());
        System.out.println(entry);
        log.add(entry);
    }

    /** @return all logged price-change events */
    public List<String> getLog() {
        return Collections.unmodifiableList(log);
    }

    public int logSize() { return log.size(); }
}
