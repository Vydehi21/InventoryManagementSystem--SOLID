package com.inventory.model.valuation;

import com.inventory.model.Product;
import java.util.List;
import java.util.ListIterator;

public class LIFOValuation implements ValuationStrategy {
    public double calculateValue(List<Product> products) {
        double total = 0;
        ListIterator<Product> it = products.listIterator(products.size());
        while (it.hasPrevious()) {
            Product p = it.previous();
            total += p.getQuantity() * p.getPrice();
        }
        return total;
    }
}