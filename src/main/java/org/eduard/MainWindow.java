package org.eduard;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class MainWindow extends JFrame
{
    ArrayList<SalaryAccount> salaryList;
    ArrayList<DepositAccount> depositList;

    JTextField txtMinBalance;
    JTextField txtCondition2;              //ex: Employer name || Currency

    JComboBox<String> comboAccountType;

    JTextArea resultZone;

    JButton filterBtn;

    public MainWindow(ArrayList<SalaryAccount> salaries, ArrayList<DepositAccount> deposits)
    {
        setTitle("Managing Salary/Deposit Accounts");
        setSize(600,450);   //I am willing to change this, if it does not work with the other's
        setLayout(new BorderLayout(10,10) );


        this.salaryList = salaries;
        this.depositList = deposits;


        JPanel input_panel = new JPanel(new GridLayout(4,2,10,10) );
        input_panel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10) );


        input_panel.add(new JLabel("Account type: ") );
        comboAccountType = new JComboBox<>(new String[]{"Salary account", "Deposit account"} );
        input_panel.add(comboAccountType);

        input_panel.add(new JLabel("Condition 1 - Minimum Balance: ") );
        txtMinBalance = new JTextField("1000");
        input_panel.add(txtMinBalance);

        input_panel.add(new JLabel("Condition 2 - Employer / Currency: ") );
        txtCondition2 = new JTextField("1000");
        input_panel.add(txtCondition2);


        filterBtn = new JButton("Filter Accounts");
        input_panel.add(filterBtn);


        resultZone = new JTextArea();
        resultZone.setEnabled(false);
        resultZone.setFont(new Font("Monoscaped",Font.PLAIN,12) );
        JScrollPane scrollPane = new JScrollPane(resultZone);


        add(input_panel, BorderLayout.NORTH); add(scrollPane, BorderLayout.CENTER);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        eventsConfigure();
    }

    private void eventsConfigure()      //In the case that this being private doesn't work with anyone,
                                        //I can try to change it
    {
        filterBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {applyFilter(); }
        });
    }

    private void applyFilter()
    {
        resultZone.setText("");

        double minBalance;

        String condition2 = txtCondition2.getText().trim().toLowerCase();
        String selectedType = (String) comboAccountType.getSelectedItem();

        int found = 0;

        try { minBalance = Double.parseDouble(txtMinBalance.getText() ); }
        catch (NumberFormatException exception)
        {
            JOptionPane.showMessageDialog(this, "Please add a valid number for balance!",
                    "Error",JOptionPane.ERROR_MESSAGE);
            return;
        }


        if ("Salary Account".equals(selectedType) )
        {
            resultZone.append("---SALARY ACCOUNTS RESULTS---\n\n");

            for (SalaryAccount sa : salaryList)
                if (sa.getBalance() >= minBalance && sa.getAngajator().toLowerCase().contains(condition2) )
                {
                    resultZone.append(sa.toString() +"\n----------------------------------------------------------\n");
                    found++;
                }
        }

        if (found == 0) resultZone.append("Found no account that respects both conditions");
    }
}
