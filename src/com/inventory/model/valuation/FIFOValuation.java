package com.inventory.model.valuation;

import com.inventory.model.Product;
import java.util.List;

public class FIFOValuation implements ValuationStrategy {
    public double calculateValue(List<Product> products) {
        double total = 0;
        for (Product p : products)
            total += p.getQuantity() * p.getPrice();
        return total;
    }
}
