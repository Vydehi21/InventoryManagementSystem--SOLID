package com.inventory.model.service;

import com.inventory.model.*;
import com.inventory.model.notification.Notifier;

import java.util.List;

public class ReorderService {
    private List<Notifier> notifiers;

    public ReorderService(List<Notifier> notifiers) {
        this.notifiers = notifiers;
    }

    public String process(Product p) {
        if (p.getQuantity() <= p.getThreshold()) {
            p.addStock(Constants.DEFAULT_REORDER_QTY);

            for (Notifier n : notifiers)
                n.notifyUser("Low stock alert for '" + p.getName() + "'");

            return "Reorder placed for " + Constants.DEFAULT_REORDER_QTY + " units of '" + p.getName() + "'";
        }
        return "";
    }
}