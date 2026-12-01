package org.leonard;

import java.time.LocalDate;
import java.util.ArrayList;

public class TenExamples {
    //cerinta 3: cate un vector cu 10 elemente din fiecare clasa, definit cu ArrayList<Object>
    private static final ArrayList<Object> currentAccounts = new ArrayList<>();
    private static final ArrayList<Object> economyAccounts = new ArrayList<>();
    public static ArrayList<Object> getCurrentAccounts() {
        return currentAccounts;
    }
    public static ArrayList<Object> getEconomyAccounts() {
        return economyAccounts;
    }

    public static void loadExamples() {
        //golim vectorii, ca un al doilea apel sa nu dubleze conturile ci doar sa incarce exemplele sa zic asa
        currentAccounts.clear();
        economyAccounts.clear();
        //10 conturi curente
        CurrentAccount c1 = new CurrentAccount();
        CurrentAccount c2 = new CurrentAccount("RO49BTRL0000000000000002", "Andrei Popescu");
        CurrentAccount c3 = new CurrentAccount("RO49BTRL0000000000000003", 1200.0, "Maria Ionescu", Currency.RON);
        CurrentAccount c4 = new CurrentAccount("RO49BTRL0000000000000004", 300.0, "Lukas Schmidt", Currency.EUR,
                new ArrayList<>(), LocalDate.of(2024, 3, 15), 720, true);
        CurrentAccount c5 = new CurrentAccount(c3);
        CurrentAccount c6 = new CurrentAccount("RO49BTRL0000000000000006", 5000.0, "Ana Dumitrescu", Currency.EUR);
        CurrentAccount c7 = new CurrentAccount("RO49BTRL0000000000000007", 750.0, "Mihai Stan", Currency.USD);
        CurrentAccount c8 = new CurrentAccount("RO49BTRL0000000000000008", 15000.0, "Ioana Georgescu", Currency.EUR,
                new ArrayList<>(), LocalDate.of(2023, 6, 1), 810, true);
        CurrentAccount c9 = new CurrentAccount("RO49BTRL0000000000000009", 50.0, "Radu Enache", Currency.RON,
                new ArrayList<>(), LocalDate.of(2025, 9, 20), 420, false);
        CurrentAccount c10 = new CurrentAccount("RO49BTRL0000000000000010", 2200.0, "Paul Weber", Currency.GBP);

        //10 conturi de economii
        EconomyAccount e1 = new EconomyAccount();
        EconomyAccount e2 = new EconomyAccount("RO49INGB0000000000000012", "Elena Radu");
        EconomyAccount e3 = new EconomyAccount("RO49INGB0000000000000013", 2500.0, "Ion Vasile", Currency.EUR);
        EconomyAccount e4 = new EconomyAccount("RO49INGB0000000000000014", 800.0, "Sofia Marin", Currency.USD,
                LocalDate.of(2025, 1, 10), new ArrayList<>(), 12, 18, 0, true);
        EconomyAccount e5 = new EconomyAccount(e3);
        EconomyAccount e6 = new EconomyAccount("RO49INGB0000000000000016", 1500.0, "Cristina Pavel", Currency.RON);
        EconomyAccount e7 = new EconomyAccount("RO49INGB0000000000000017", 400.0, "Marco Rossi", Currency.EUR);
        EconomyAccount e8 = new EconomyAccount("RO49INGB0000000000000018", 10000.0, "Victor Lungu", Currency.EUR,
                LocalDate.of(2022, 11, 5), new ArrayList<>(), 100, 12, 3, true);
        EconomyAccount e9 = new EconomyAccount("RO49INGB0000000000000019", 300.0, "Diana Popa", Currency.RON,
                LocalDate.of(2025, 5, 15), new ArrayList<>(), 10, 24, 0, false);
        EconomyAccount e10 = new EconomyAccount("RO49INGB0000000000000020", 6000.0, "Emma Clarke", Currency.GBP);

        //operatii
        c3.deposit(250.0);
        c3.withdraw(100.0);
        // intra pe minus dar in limita de imprumut
        c4.withdraw(900.0);
        c5.deposit(50.0);
        e3.deposit(500.0);
        e3.withdraw(300.0);
        e4.withdraw(150.0);

        currentAccounts.add(c1);
        currentAccounts.add(c2);
        currentAccounts.add(c3);
        currentAccounts.add(c4);
        currentAccounts.add(c5);
        currentAccounts.add(c6);
        currentAccounts.add(c7);
        currentAccounts.add(c8);
        currentAccounts.add(c9);
        currentAccounts.add(c10);

        economyAccounts.add(e1);
        economyAccounts.add(e2);
        economyAccounts.add(e3);
        economyAccounts.add(e4);
        economyAccounts.add(e5);
        economyAccounts.add(e6);
        economyAccounts.add(e7);
        economyAccounts.add(e8);
        economyAccounts.add(e9);
        economyAccounts.add(e10);

        printAccounts("Current Accounts", currentAccounts);
        printAccounts("Economy Accounts", economyAccounts);
    }

    //parcurgerea vectorului si afisarea tuturor elementelor
    public static void printAccounts(String title, ArrayList<Object> accounts) {
        System.out.println("\n-=-=-= Print Accounts Leonard: " + title + " =-=-=-");
        for (Object o : accounts) {
            //vectorul e de Object, deci verificam tipul inainte de a apela metode din BankAccount
            if (o instanceof BankAccount account) {
                System.out.println(account);
                account.displayInterest();
            }
        }
    }

    /*
        try {
            e2.withdraw(50.0);       // ar cobori sub soldul minim de 100
        } catch (IllegalArgumentException ex) {
            System.out.println("[EconomyAccount] Withdrawal refused: " + ex.getMessage());
        }
        try {
            c4.withdraw(10.0);       // are deja datorie
        } catch (IllegalArgumentException ex) {
            System.out.println("[CurrentAccount] Withdrawal refused: " + ex.getMessage());
        }
        */
}
