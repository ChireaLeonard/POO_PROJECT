package org.eduard;

import org.leonard.BankAccount;
import org.leonard.Currency;

import javax.swing.SwingUtilities;
import java.util.ArrayList;

public class Testing_Interface
{
    public static void testing()
    {
        ArrayList<BankAccount> list = new ArrayList<>();

        System.out.println('\n');


        for (int i = 1; i<=10; i++)
        {
            list.add(new SalaryAccount("RO"+i, "Name: "+i, 1000*i,
                    4000+i*100, 200, 5.0, "Company "+i, 10)
            {
                @Override
                public void withdraw(double sum) {/**/}

                @Override
                public void deposit(double sum) {/**/}
            });
        }

        System.out.println("---Print Accounts---Salary Accounts---");
        for (BankAccount account : list)
        {
            System.out.println(account.toString());
        }


        System.out.println("\n\n");


        ArrayList<BankAccount> lista = new ArrayList<>();

        for (int i = 1; i<=10; i++)
        {
           lista.add(new DepositAccount("DE"+i,"Name: "+i,5000*i,
                    5000,3.5,12,1.0,Currency.EUR)
            {
                @Override
                public void withdraw(double sum) {/**/}

                @Override
                public void deposit(double sum) {/**/}
            });
        }

        System.out.println("---Print Accounts---Deposit Accounts---");
        for (BankAccount a : lista)
        {
            System.out.println(a.toString());
        }


        ///------------------------------------------------------------------------------------------------------------

        //Sorry to anyone for the late hour
        ArrayList<SalaryAccount> salaryAccounts = ManageFiles.readFromFile("salaries.dat"); //This file can be changed
        ArrayList<DepositAccount> depositAccounts = ManageFiles.readFromFile("deposits.dat");

        if (salaryAccounts.isEmpty() )
        {
            for (int i = 1; i <= 10; i++)
                salaryAccounts.add(new SalaryAccount("RO00SAL"+i,"Employee: "+i,1500*i,
                        3000+i*200,500,5.0,
                        (i%2==0 ? "Bitdef" : "UiPath"),15) {
                    @Override
                    public void withdraw(double sum) {/**/}

                    @Override
                    public void deposit(double sum) {/**/}
                });
        }

        if (depositAccounts.isEmpty() )
        {
            for (int i = 1; i <= 10; i++)
                depositAccounts.add(new DepositAccount("RO00DE"+i,"Employee: "+i,5000*i,
                        5000*i,4.5,12,1.0,Currency.EUR) {
                    @Override
                    public void withdraw(double sum) {/**/}

                    @Override
                    public void deposit(double sum) {/**/}
                });
        }

        SwingUtilities.invokeLater( () -> {
            MainWindow window = new MainWindow(salaryAccounts, depositAccounts);
            window.setVisible(true);
        });
    }

    public static void filterAccounts(ArrayList<BankAccount> list, double minimumBalance, Currency currentCurrency)
    {
        for (BankAccount c : list)
            if (c.getBalance() >= minimumBalance)
            {
                if (c instanceof DepositAccount)
                    System.out.println("Found an eligible Deposit Account: "+ c.getBeneficiaryName());
                else if (c instanceof SalaryAccount)
                    System.out.println("Found an eligible Salary Account: "+ c.getBeneficiaryName());
            }
    }
}
