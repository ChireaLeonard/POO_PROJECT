package org.payment;

import org.leonard.Currency;

import javax.swing.JButton;
import javax.swing.SwingUtilities;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class PaymentUserInterface extends JFrame {
    private final ArrayList<Object> items;
    private final JTextArea results = new JTextArea();

    public PaymentUserInterface(ArrayList<Object> items) {
        this.items = items;
        setTitle("Payments");
        setSize(720, 480);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JComboBox<Currency> currency = new JComboBox<>(Currency.values());
        currency.setSelectedItem(Currency.RON);
        JComboBox<String> type = new JComboBox<>(new String[]{"cash", "card"});
        JButton byType = new JButton("Search");

        JTextField min = new JTextField("10", 6);
        JTextField max = new JTextField("100", 6);
        JButton byAmount = new JButton("Search");

        JPanel typeRow = new JPanel(new FlowLayout(FlowLayout.LEFT));
        typeRow.add(new JLabel("Currency:"));
        typeRow.add(currency);
        typeRow.add(new JLabel("Type:"));
        typeRow.add(type);
        typeRow.add(byType);

        JPanel amountRow = new JPanel(new FlowLayout(FlowLayout.LEFT));
        amountRow.add(new JLabel("Min amount:"));
        amountRow.add(min);
        amountRow.add(new JLabel("Max amount:"));
        amountRow.add(max);
        amountRow.add(byAmount);

        JPanel inputs = new JPanel(new GridLayout(2, 1));
        inputs.add(typeRow);
        inputs.add(amountRow);

        results.setEditable(false);
        add(inputs, BorderLayout.NORTH);
        add(new JScrollPane(results), BorderLayout.CENTER);

        byType.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                show(PaymentList.byCurrencyAndType(
                        items, (Currency) currency.getSelectedItem(), (String) type.getSelectedItem()));
            }
        });
        byAmount.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double minAmount = Double.parseDouble(min.getText().trim());
                    double maxAmount = Double.parseDouble(max.getText().trim());
                    show(PaymentList.byAmountRange(items, minAmount, maxAmount));
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(PaymentUserInterface.this, "Enter a valid min and max.",
                            "Warning", JOptionPane.WARNING_MESSAGE);
                }
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new PaymentUserInterface(PaymentList.sampleItems());
            }
        });
    }

    private void show(ArrayList<Payment> found) {
        if (found.isEmpty()) {
            results.setText("No payments match.");
            return;
        }
        results.setText("");
        for (Payment p : found) {
            results.append(p.toString() + "\n");
        }
    }
}
