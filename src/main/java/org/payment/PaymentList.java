package org.payment;

import org.card.BankCard;
import org.leonard.Currency;

import java.util.ArrayList;

public class PaymentList {
    public static void displayTenOfEach() {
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

        System.out.println("\n-=-=-= 10 Payment, 10 CashPayment, 10 CardPayment =-=-=-");
        for (Object item : items) {
            System.out.println(item);
        }
    }

    public static void main(String[] args) {
        displayTenOfEach();
    }
}
