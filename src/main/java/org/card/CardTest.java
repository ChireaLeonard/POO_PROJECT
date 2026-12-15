package org.card;

import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;

import org.leonard.Currency;
import org.card.CardUserInterface;

public class CardTest {
    public static void Test()
    {
        // Debit Card
        ArrayList<DebitCard> debitCards = new ArrayList<>();
        debitCards.add(new DebitCard("4336980270982630", "Andrei Popescu", 8, 2028, "123", 4520.75, false, "BTRLRO22", Currency.RON, 5000.0));
        debitCards.add(new DebitCard("5363032239765392", "Maria Ionescu", 3, 2027, "456", 12890.40, false, "BRDEROBU", Currency.RON, 10000.0));
        debitCards.add(new DebitCard("4004881800798556", "Cristian Dumitrescu", 11, 2029, "789", 760.20, true, "RNCBROBU", Currency.RON, 2000.0));
        debitCards.add(new DebitCard("5466304396698203", "Elena Stoica", 6, 2026, "234", 2300.00, false, "INGBROBU", Currency.EUR, 3000.0));
        debitCards.add(new DebitCard("4112880063591855", "Alexandru Gheorghe", 1, 2030, "567", 35400.90, false, "RZBRROBU", Currency.RON, 20000.0));
        debitCards.add(new DebitCard("5116067910513125", "Ioana Constantin", 9, 2028, "890", 150.55, false, "BACXROBU", Currency.RON, 1500.0));
        debitCards.add(new DebitCard("4459658796002908", "Mihai Munteanu", 12, 2027, "321", 8200.00, false, "BTRLRO22", Currency.USD, 7500.0));
        debitCards.add(new DebitCard("5581970929006047", "Diana Radu", 4, 2029, "654", 0.00, true, "BRDEROBU", Currency.RON, 4000.0));
        debitCards.add(new DebitCard("4621421190068048", "Bogdan Marin", 7, 2028, "987", 15750.30, false, "RNCBROBU", Currency.EUR, 12000.0));
        debitCards.add(new DebitCard("5275860113734325", "Ana-Maria Tudor", 10, 2030, "147", 5980.65, false, "INGBROBU", Currency.RON, 6000.0));

        ArrayList<CreditCard> creditCards = new ArrayList<>();
        creditCards.add(new CreditCard("4413044970426236", "Vlad Stanciu", 5, 2028, "312", 8500.00, false, 10000.0));
        creditCards.add(new CreditCard("5262232887260025", "Laura Barbu", 2, 2029, "645", 2300.50, false, 5000.0));
        creditCards.add(new CreditCard("4761355027171833", "Răzvan Dinu", 10, 2027, "978", 0.00, true, 3000.0));
        creditCards.add(new CreditCard("5450351455897927", "Georgiana Neagu", 7, 2030, "201", 14200.00, false, 15000.0));
        creditCards.add(new CreditCard("4671706940732722", "Florin Lungu", 3, 2026, "534", 950.75, false, 2500.0));
        creditCards.add(new CreditCard("5333718878574924", "Raluca Păun", 12, 2028, "867", 19800.00, false, 25000.0));
        creditCards.add(new CreditCard("4053886654117340", "Sorin Moldovan", 9, 2029, "190", 400.00, true, 8000.0));
        creditCards.add(new CreditCard("5433345153292441", "Teodora Cristea", 6, 2027, "423", 6750.25, false, 7000.0));
        creditCards.add(new CreditCard("4281207548172215", "Lucian Oprea", 1, 2031, "756", 31000.00, false, 40000.0));
        creditCards.add(new CreditCard("5519554041892539", "Cătălina Vasilescu", 8, 2028, "089", 1200.00, false, 6000.0));

        // Show cards with the expiration year being under 2028
        System.out.println("Debit cards and credit cards with the expiration date under 2028: ");
        for (DebitCard d : debitCards)
        {
            if (d.getExpirationYear() < 2028)
                System.out.println(d);
        }
        for (CreditCard c : creditCards)
        {
            if (c.getExpirationYear() < 2028)
                System.out.println(c);
        }

        // Normal show
        System.out.println("\n----- Debit Cards ------");
        for (DebitCard d : debitCards)
        {
            System.out.println(d);
        }
        System.out.println("\n ----- Credit Cards -----");
        for (CreditCard c : creditCards)
        {
            System.out.println(c);
        }
        System.out.println(" ");

        Scanner scanner = new Scanner(System.in);
        System.out.println("----- Debit card -----");
        System.out.println("Input the currency you need to search for:");
        String currency = scanner.nextLine();
        System.out.println("Input the minimum card limit:");
        double minCardLim = scanner.nextDouble();
        checkDebitCards(debitCards,currency,minCardLim);
        System.out.println("----- Credit card -----");
        System.out.println("Input maximum funds:");
        double maxFunds = scanner.nextDouble();
        System.out.println("Input funds left:");
        double fundsLeft = scanner.nextDouble();
        checkCreditCards(creditCards,maxFunds,fundsLeft);

        CardUserInterface.OpenInterface(debitCards,creditCards);
    }

    public static void checkDebitCards(ArrayList<DebitCard> list, String currency, double minCardLimit)
    {
        int count = 0;
        System.out.println("Debit Cards with the following specifications:");
        for (DebitCard d : list)
        {
            if (d.getCardLimit() >= minCardLimit && Objects.equals(d.getMainCurrency().toString(), currency))
            {
                count++;
                System.out.print(d + "\n");
            }
        }
        if (count == 0)
            System.out.println("No cards were found");
    }

    public static void checkCreditCards(ArrayList<CreditCard> list, double maximumFunds, double fundsLeft)
    {
        int count = 0;
        System.out.println("Credit Cards with the following specifications:");
        for (CreditCard c : list)
        {
            if (c.getMaximumFunds() <= maximumFunds && fundsLeft >= c.getFunds())
            {
                count++;
                System.out.print(c + "\n");
            }
        }
        if (count == 0)
            System.out.println("No cards were found");
    }

}
