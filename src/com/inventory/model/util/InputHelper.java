package com.inventory.model.util;

import java.util.*;
import com.inventory.model.*;

public class InputHelper {
    private Scanner sc;

    public InputHelper(Scanner sc) { this.sc = sc; }

    public int getInt(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                int v = sc.nextInt();
                if (v <= 0 || v > Constants.MAX_LIMIT)
                    throw new IllegalArgumentException("Enter valid range");
                return v;
            } catch (InputMismatchException e) {
                System.out.println("Invalid number input");
                sc.nextLine();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public double getDouble(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                double v = sc.nextDouble();
                if (v <= 0) throw new IllegalArgumentException("Must be > 0");
                return v;
            } catch (InputMismatchException e) {
                System.out.println("Invalid decimal input");
                sc.nextLine();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public String getStr(String msg) {
        sc.nextLine();
        System.out.print(msg);
        String input = sc.nextLine();
        if (input == null || input.isBlank())
            throw new IllegalArgumentException("Invalid string input");
        return input;
    }
}