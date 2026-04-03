package com.inventory.model;

import com.inventory.model.*;
import com.inventory.model.notification.*;
import com.inventory.model.service.*;
import com.inventory.model.util.*;
import com.inventory.model.valuation.*;

import java.util.*;

public class InventoryApp {

    public void start() {
        Scanner sc = new Scanner(System.in);
        InputHelper in = new InputHelper(sc);

        InventoryService service = new InventoryService(
            new ReorderService(Arrays.asList(new EmailNotifier(), new SMSNotifier()))
        );

        while (true) {
        	System.out.println("\n===== INVENTORY MANAGEMENT SYSTEM =====");
        	System.out.println("1. Add New Product");
        	System.out.println("2. Update Product Stock");
        	System.out.println("3. Remove Stock");
        	System.out.println("4. Delete Product");
        	System.out.println("5. View All Products");
        	System.out.println("6. Calculate Inventory Value");
        	System.out.println("7. Exit");
            int c = in.getInt("Choice: ");

            try {
                switch (c) {
                    case 1:
                        service.add(new NonPerishableProduct(
                            in.getStr("Name: "),
                            in.getInt("Qty: "),
                            in.getDouble("Price: "),
                            5));
                        break;

                    case 2:
                        service.update(in.getStr("Name: "), in.getInt("Qty: "));
                        break;

                    case 3:
                        System.out.println(service.remove(in.getStr("Name: "), in.getInt("Qty: ")));
                        break;

                    case 4:
                        service.delete(in.getStr("Name: "));
                        break;

                    case 5:
                        for (Product p : service.all())
                            System.out.println(p.getName() + " | Qty: " + p.getQuantity());
                        break;

                    case 6:
                        int m;
                        while (true) {
                            System.out.println("1.FIFO 2.LIFO");
                            m = in.getInt("Choice: ");
                            if (m == 1 || m == 2) break;
                        }
                        System.out.println("Value: $" + service.value(
                            m == 1 ? new FIFOValuation() : new LIFOValuation()));
                        break;

                    case 7:
                        return;
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid input: " + e.getMessage());
            } catch (NoSuchElementException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}