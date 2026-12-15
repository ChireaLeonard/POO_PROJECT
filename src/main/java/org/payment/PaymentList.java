package org.payment;

import org.card.BankCard;
import org.leonard.Currency;

import java.util.ArrayList;
import java.util.Scanner;

public class PaymentList {
    private static final Scanner IN = new Scanner(System.in);

    public static ArrayList<Payment> byCurrencyAndType(ArrayList<Object> items, Currency currency, String type) {
        ArrayList<Payment> found = new ArrayList<>();
        for (Object item : items) {
            boolean typeMatch = type.equals("cash") ? item instanceof CashPayment : item instanceof CardPayment;
            if (item instanceof Payment p && p.getCurrency() == currency && typeMatch) {
                found.add(p);
            }
        }
        return found;
    }

    public static ArrayList<Payment> byAmountRange(ArrayList<Object> items, double min, double max) {
        ArrayList<Payment> found = new ArrayList<>();
        for (Object item : items) {
            if (item instanceof Payment p && p.getAmount() >= min && p.getAmount() <= max) {
                found.add(p);
            }
        }
        return found;
    }

    public static void displayByCurrencyAndType(ArrayList<Object> items) {
        try {
            System.out.print("Currency (EUR, RON, USD...): ");
            Currency currency = Currency.valueOf(IN.next().trim().toUpperCase());
            System.out.print("Type (cash/card): ");
            String type = IN.next().trim().toLowerCase();
            if (!type.equals("cash") && !type.equals("card")) {
                System.out.println("Type must be cash or card.");
                return;
            }
            for (Payment p : byCurrencyAndType(items, currency, type)) {
                System.out.println(p);
            }
        } catch (RuntimeException e) {
            System.out.println("Invalid currency or type.");
            IN.nextLine();
        }
    }

    public static void displayByAmountRange(ArrayList<Object> items) {
        try {
            System.out.print("Min amount: ");
            double min = IN.nextDouble();
            System.out.print("Max amount: ");
            double max = IN.nextDouble();
            for (Payment p : byAmountRange(items, min, max)) {
                System.out.println(p);
            }
        } catch (RuntimeException e) {
            System.out.println("Invalid amount.");
            IN.nextLine();
        }
    }

    public static ArrayList<Object> sampleItems() {
        ArrayList<Object> items = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            items.add(new Payment(10.0 * i, "Freddy", Currency.EUR, "PAY-" + i,
                    "Payment " + i, "2026-12-0" + ((i % 9) + 1), i % 2 == 0));
            items.add(new CashPayment(15.0 * i, "Freddy", Currency.RON, "CASH-" + i,
                    "Cash payment " + i, "2026-12-0" + ((i % 9) + 1), true,
                    15.0 * i + 5, "Freddy", "R-" + i, false));
            items.add(new CardPayment(20.0 * i, "Freddy", Currency.USD, "CARD-" + i,
                    "Card payment " + i, "2026-12-0" + ((i % 9) + 1), true,
                    new BankCard(String.format("%016d", i), "Freddy", 12, 2028, "123", 500, false),
                    "AUTH-" + i, 1, i % 2 == 0));
        }
        return items;
    }

    public static void displayTenOfEach() {
        ArrayList<Object> items = sampleItems();
        System.out.println("\n-=-=-= 10 Payment, 10 CashPayment, 10 CardPayment =-=-=-");
        displayByCurrencyAndType(items);
        displayByAmountRange(items);
    }

    public static void main(String[] args) {
        displayTenOfEach();
    }
}
