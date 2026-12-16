package org.leonard;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class AccountsGUI extends JFrame {
    //=====================================================================================================
    // COMPONENTS USED IN LAYOUT
    //=====================================================================================================

    private final JTextField currentMinBalanceField = new JTextField(8);
    private final JComboBox<Currency> currencyBox = new JComboBox<>(Currency.values());

    private final JTextField economyMinBalanceField = new JTextField(8);
    private final JComboBox<Integer> durationBox = new JComboBox<>(new Integer[]{12, 18, 24});

    private final JTextArea resultArea = new JTextArea();

    //=====================================================================================================
    // CONSTRUCTOR | LAYOUT DESIGN
    //=====================================================================================================

    public AccountsGUI() {
        super("Leonard - Current & Economy accounts");
        //Dispose pentru a inchide doar fereastra curenta, nu toata aplicatia
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10,10));

        //Sectiune pentru cele 2 filtre
        JPanel filtersPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        filtersPanel.add(createCurrentAccountsPanel());
        filtersPanel.add(createEconomyAccountsPanel());
        add(filtersPanel, BorderLayout.NORTH);

        //Result box din centru
        resultArea.setEditable(false);
        resultArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        add(new JScrollPane(resultArea), BorderLayout.CENTER);

        setSize(900,700);
        setLocationRelativeTo(null); //ca sa apara in centrul ecranului
    }

    //=====================================================================================================
    // ECONOMY ACCOUNT & CURRENT ACCOUNT PANELS
    //=====================================================================================================

    private JPanel createCurrentAccountsPanel() {
        //Flowlayout aranjeaza elem in ordinea adaugirii lor
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        currentMinBalanceField.setText("500");
        JButton searchButton = new JButton("Search");
        searchButton.addActionListener(e -> searchCurrentAccounts());

        panel.add(new JLabel("Minimum balance:"));
        panel.add(currentMinBalanceField);
        panel.add(new JLabel("Currency:"));
        panel.add(currencyBox);
        panel.add(searchButton);
        return panel;
    }

    private JPanel createEconomyAccountsPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        economyMinBalanceField.setText("500");
        JButton searchButton = new JButton("Search");
        searchButton.addActionListener(e -> searchEconomyAccounts());

        panel.add(new JLabel("Minimum balance:"));
        panel.add(economyMinBalanceField);
        panel.add(new JLabel("Duration:"));
        panel.add(durationBox);
        panel.add(searchButton);
        return panel;
    }

    //=====================================================================================================
    // FILTER METHODS
    //=====================================================================================================

    private void searchCurrentAccounts() {
        Double minBalance = readNumber(currentMinBalanceField);
        if (minBalance == null) return;
        Currency currency = (Currency) currencyBox.getSelectedItem();

        ArrayList<CurrentAccount> matchingItems = UserChoice.filterCurrentAccounts(minBalance,currency);
        showResults("Current accounts with balance >= " + minBalance + " and currency " + currency, matchingItems);
    }

    private void searchEconomyAccounts() {
        Double minBalance = readNumber(economyMinBalanceField);
        if (minBalance == null) return;
        int duration = (Integer) durationBox.getSelectedItem();
        ArrayList<EconomyAccount> matchingItems = UserChoice.filterEconomyAccounts(duration, minBalance);
        showResults("Economy accounts with duration = " + duration + " months and balance >= " + minBalance, matchingItems);
    }

    //=====================================================================================================
    // HELPER METHODS
    //=====================================================================================================

    private Double readNumber(JTextField field) {
        try {
            return Double.parseDouble(field.getText().trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "\"" + field.getText() + "\" is not a valid number.",
                    "Invalid input", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    private void showResults(String title, ArrayList<? extends BankAccount> accounts) {
        StringBuilder text = new StringBuilder();
        text.append(title).append("\n");
        text.append("Found: ").append(accounts.size()).append(" account(s)\n\n");
        if (accounts.isEmpty()) {
            text.append("No accounts match the given conditions.");
        }
        for (BankAccount account : accounts) {
            text.append(account).append("\n\n");
        }
        resultArea.setText(text.toString());
        //scroll inapoi sus
        resultArea.setCaretPosition(0);
    }

    //=====================================================================================================
    // WINDOW DISPLAY | OPEN METHOD
    //=====================================================================================================
    public static void open() {
        if (TenExamples.getCurrentAccounts().isEmpty()) {
            TenExamples.loadExamples();
        }
        //ca sa ruleze pe threadul EDT in loc de cel al mainului si conform ORACLE folosim invokeLater
        //daca nu se fol invokeLater pot aparea buguri greu de replicat
        SwingUtilities.invokeLater(()->new AccountsGUI().setVisible(true));
    }
}
