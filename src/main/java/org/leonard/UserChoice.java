package org.leonard;

import java.util.ArrayList;
import java.util.Scanner;

public class UserChoice {
    public static ArrayList<CurrentAccount> filterCurrentAccounts(double minBalance, Currency currency) {
        ArrayList<CurrentAccount> result = new ArrayList<>();
        for (Object accountObj: TenExamples.getCurrentAccounts()) {
            if (accountObj instanceof CurrentAccount account
                    && account.getBalance() >= minBalance
                    && account.getCurrency() == currency) {
                result.add(account);
            }
        }
        return result;
    }

    public static ArrayList<EconomyAccount> filterEconomyAccounts(int durationMonths, double minBalance) {
        ArrayList<EconomyAccount> result = new ArrayList<>();
        for (Object accountObj : TenExamples.getEconomyAccounts()) {
            if (accountObj instanceof EconomyAccount account
                    && account.getDepositDurationMonths() == durationMonths
                    && account.getBalance() >= minBalance) {
                result.add(account);
            }
        }
        return result;
    }

    //Afisare strict in consola, de schimbat in cerinta 5
    private static void printResult(ArrayList<? extends BankAccount> accounts) {
        if (accounts.isEmpty()) {
            System.out.println("No accounts match the given conditions.");
            return;
        }
        for (BankAccount acc : accounts) {
            System.out.println(acc);
        }
    }

    public static void run() {
        try {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Current accounts - minimum balance: ");
            double minBalance = scanner.nextDouble();
            System.out.print("Current accounts - currency (RON, EUR, USD, GBP...): ");
            Currency currency = Currency.valueOf(scanner.next().toUpperCase());
            System.out.println("\n-=-=-=-=-=" + "Filter Results" + "=-=-=-=-=-");
            printResult(filterCurrentAccounts(minBalance, currency));

            System.out.print("Economy accounts - deposit duration (12/18/24 months): ");
            int duration = scanner.nextInt();
            System.out.print("Economy accounts - minimum balance: ");
            double minEconomyBalance = scanner.nextDouble();
            System.out.println("\n-=-=-=-=-=" + "Filter Results" + "=-=-=-=-=-");
            printResult(filterEconomyAccounts(duration, minEconomyBalance));

            System.out.println("\n-=-=-=-=-= " + "END OF FILTER FOR CURR/ECON ACCOUNTS" + "=-=-=-=-=-");


        } catch (java.util.InputMismatchException e) {
            System.out.println("Incorrect input. Please enter values in the specified format");
        } catch (IllegalArgumentException e) {
            System.out.println("Unknown currency. Available currencies: " + java.util.Arrays.toString(Currency.values()));
        }
    }
}
