package org.card;

import org.leonard.Currency;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Objects;

public class CardUserInterface extends JFrame{
    CardLayout layout = new CardLayout();
    JPanel panel = new JPanel(layout);

    ArrayList<DebitCard> debitCardArrayList;
    ArrayList<CreditCard> creditCardArrayList;

    public CardUserInterface(ArrayList<DebitCard> debitCards, ArrayList<CreditCard> creditCards)
    {
        debitCardArrayList = debitCards;
        creditCardArrayList = creditCards;
        setTitle("Card Testing");
        setSize(720,480);

        panel.add(MainMenu(), "MENU");
        panel.add(DebitMenu(), "DEBIT");
        panel.add(CreditMenu(), "CREDIT");

        add(panel);
        layout.show(panel, "MENU");

        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private JPanel MainMenu()
    {
        JPanel menuPanel = new JPanel(new GridLayout(4,1,10,10));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(50,150,50,150));

        JLabel label = new JLabel("Select your card type", SwingConstants.CENTER);
        JButton buttonDebit = new JButton("Debit card");
        JButton buttonCredit = new JButton("Credit card");
        JButton buttonExit = new JButton("Exit");

        buttonDebit.addActionListener(e -> {
            layout.show(panel,"DEBIT");
        });
        buttonCredit.addActionListener(e -> {
            layout.show(panel,"CREDIT");
        });
        buttonExit.addActionListener(e -> {
            System.exit(0);
        });

        menuPanel.add(label);
        menuPanel.add(buttonDebit);
        menuPanel.add(buttonCredit);
        menuPanel.add(buttonExit);

        return menuPanel;
    }

    private JPanel DebitMenu()
    {
        JPanel debitPanel = new JPanel(new BorderLayout());
        JPanel inputPanel = new JPanel(new FlowLayout());

        JLabel labelDebitCurrency = new JLabel("Currency: ");
        JLabel labelDebitMinCardLimit = new JLabel("Minimum card limit: ");
        JTextField textDebitCurrency = new JTextField(6);
        JTextField textDebitMinCardLimit = new JTextField(12);
        JButton buttonSearch = new JButton("Search");

        inputPanel.add(labelDebitCurrency);
        inputPanel.add(textDebitCurrency);
        inputPanel.add(labelDebitMinCardLimit);
        inputPanel.add(textDebitMinCardLimit);
        inputPanel.add(buttonSearch);

        JButton buttonBack = new JButton("Back");
        JTextArea results = new JTextArea();

        results.setEditable(false);
        buttonBack.addActionListener(e -> {
            layout.show(panel, "MENU");
        });
        buttonSearch.addActionListener(e -> {
            boolean canContinue = false;
            boolean numberValid = false;
            double nr = 0;
            try {
                nr = Double.parseDouble(textDebitMinCardLimit.getText());
                numberValid = true;
            }
            catch (NumberFormatException exception)
            {
                JOptionPane.showMessageDialog(this, "Please enter a valid number.","Warning",JOptionPane.WARNING_MESSAGE);
                numberValid = false;
            }
            for (Currency c : Currency.values())
            {
                if (!c.name().equalsIgnoreCase(textDebitCurrency.getText()))
                {
                    JOptionPane.showMessageDialog(this, "Entered currency is not valid", "Warning", JOptionPane.WARNING_MESSAGE);
                    canContinue = false;
                    break;
                }
                else {
                    canContinue = true;
                    break;
                }
            }
            if (canContinue && !textDebitMinCardLimit.getText().isEmpty() && numberValid)
            {
                results.setText("");
                int count = 0;
                for (DebitCard d : debitCardArrayList)
                {
                    if (d.getCardLimit() >= nr && Objects.equals(d.getMainCurrency().toString(), textDebitCurrency.getText()))
                    {
                        count++;
                        results.append(d.toString() + "\n");
                        numberValid = false;
                        canContinue = false;
                    }
                }
                if (count == 0) {
                    {
                        results.setText("No cards with the entered conditions were found.");
                        numberValid = false;
                        canContinue = false;
                    }
                }
            }
        });

        debitPanel.add(inputPanel, BorderLayout.NORTH);
        debitPanel.add(new JScrollPane(results), BorderLayout.CENTER);
        debitPanel.add(buttonBack,BorderLayout.SOUTH);

        return debitPanel;
    }

    private JPanel CreditMenu()
    {
        JPanel creditPanel = new JPanel(new BorderLayout());
        JPanel inputPanel = new JPanel(new FlowLayout());

        JLabel labelCreditMaximumFunds = new JLabel("Maximum funds: ");
        JLabel labelCreditFundsLeft = new JLabel("Funds left: ");
        JTextField textCreditMaximumFunds = new JTextField(12);
        JTextField textFundsLeft = new JTextField(12);
        JButton buttonSearch = new JButton("Search");

        inputPanel.add(labelCreditMaximumFunds);
        inputPanel.add(textCreditMaximumFunds);
        inputPanel.add(labelCreditFundsLeft);
        inputPanel.add(textFundsLeft);
        inputPanel.add(buttonSearch);

        JButton buttonBack = new JButton("Back");
        JTextArea results = new JTextArea();

        results.setEditable(false);
        buttonBack.addActionListener(e -> {
            layout.show(panel, "MENU");
        });
        buttonSearch.addActionListener(e -> {
            boolean numberValid = false;
            double maxFunds = 0;
            double fundsLeft = 0;
            try {
                maxFunds = Double.parseDouble(textCreditMaximumFunds.getText());
                numberValid = true;
            } catch (NumberFormatException exception) {
                JOptionPane.showMessageDialog(this, "Maximum funds was not entered correctly.","Warning",JOptionPane.WARNING_MESSAGE);
                numberValid = false;
            }
            try {
                fundsLeft = Double.parseDouble(textFundsLeft.getText());
                numberValid = true;
            } catch (NumberFormatException exception) {
                JOptionPane.showMessageDialog(this, "Funds left was not entered correctly.","Warning",JOptionPane.WARNING_MESSAGE);
                numberValid = false;
            }

            results.setText("");
            if (numberValid && !textCreditMaximumFunds.getText().isEmpty() && !textFundsLeft.getText().isEmpty())
            {
                int count = 0;
                for (CreditCard c : creditCardArrayList)
                {
                    if (c.getMaximumFunds() <= maxFunds && fundsLeft >= c.getFunds())
                    {
                        count++;
                        results.append(c.toString() + "\n");
                    }
                }
                if (count == 0)
                    results.setText("No cards were found.");
            }
        });

        creditPanel.add(inputPanel, BorderLayout.NORTH);
        creditPanel.add(new JScrollPane(results), BorderLayout.CENTER);
        creditPanel.add(buttonBack,BorderLayout.SOUTH);

        return creditPanel;
    }

    public static void OpenInterface(ArrayList<DebitCard> debitCards, ArrayList<CreditCard> creditCards) {
        new CardUserInterface(debitCards,creditCards);
    }
}
