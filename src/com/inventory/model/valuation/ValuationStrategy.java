package com.inventory.model.valuation;

import com.inventory.model.Product;
import java.util.List;

public interface ValuationStrategy {
    double calculateValue(List<Product> products);
}