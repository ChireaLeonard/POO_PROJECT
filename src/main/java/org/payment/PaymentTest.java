package org.payment;

import org.card.BankCard;
import org.leonard.Currency;

public class PaymentTest {
    public static void testing() {
        System.out.println("\n-=-=-= Payment constructors =-=-=-");
        Payment paymentDefault = new Payment();
        Payment paymentFull = new Payment(25.50, "Freddy", Currency.EUR, "PAY-001",
                "Books", "2026-12-01", true);
        Payment paymentCopy = new Payment(paymentFull);
        System.out.println(paymentDefault);
        System.out.println(paymentFull);
        System.out.println(paymentCopy);

        System.out.println("\n-=-=-= CashPayment constructors =-=-=-");
        CashPayment cashDefault = new CashPayment();
        CashPayment cashFull = new CashPayment(50.00, "Freddy", Currency.RON, "CASH-001",
                "Groceries", "2026-12-01", true, 60.00, "Freddy", "R-100", false);
        CashPayment cashCopy = new CashPayment(cashFull);
        System.out.println(cashDefault);
        System.out.println(cashFull);
        System.out.println(cashCopy);

        System.out.println("\n-=-=-= CardPayment constructors =-=-=-");
        BankCard sampleCard = new BankCard("4111111111111111", "Freddy", 12, 2028, "123", 500, false);
        CardPayment cardDefault = new CardPayment();
        CardPayment cardFull = new CardPayment(80.00, "Freddy", Currency.EUR, "CARD-001",
                "Lunch", "2026-12-01", true, sampleCard, "AUTH-77", 1, true);
        CardPayment cardPartial = new CardPayment(40.00, "Freddy", Currency.USD, sampleCard);
        CardPayment cardShort = new CardPayment(15.00, "Freddy", sampleCard);
        CardPayment cardCopy = new CardPayment(cardFull);
        System.out.println(cardDefault);
        System.out.println(cardFull);
        System.out.println(cardPartial);
        System.out.println(cardShort);
        System.out.println(cardCopy);

        PaymentList.displayTenOfEach();
    }

    public static void main(String[] args) {
        testing();
    }
}
