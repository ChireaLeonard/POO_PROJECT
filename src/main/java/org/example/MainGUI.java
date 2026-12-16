package org.example;

import org.eduard.Testing_Interface;
import org.leonard.AccountsGUI;
import org.payment.PaymentList;
import org.payment.PaymentUserInterface;

import javax.swing.*;
import java.awt.*;

//CERINTA 5: meniul principal - cate un buton care deschide interfata grafica a fiecarui membru
public class MainGUI extends JFrame {
    //=====================================================================================================
    // CONSTRUCTOR | LAYOUT DESIGN
    //=====================================================================================================
    public MainGUI() {
        super("POO Project - Main menu");
        //EXIT doar aici: inchiderea meniului principal inchide toata aplicatia
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JLabel titleLabel = new JLabel("Choose an interface", SwingConstants.CENTER);
        titleLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
        add(titleLabel, BorderLayout.NORTH);

        //cate un rand pentru fiecare membru, toate butoanele de aceeasi marime
        JPanel buttonsPanel = new JPanel(new GridLayout(5, 1, 10, 10));

        JButton leonardButton = new JButton("Leonard - Current & Economy accounts");
        leonardButton.addActionListener(e -> openLeonardGUI());
        buttonsPanel.add(leonardButton);

        JButton eduardButton = new JButton("Eduard - Salary & Deposit accounts");
        eduardButton.addActionListener(e -> openEduardGUI());
        buttonsPanel.add(eduardButton);

        JButton freddyButton = new JButton("Freddy - Payments");
        freddyButton.addActionListener(e -> openFreddyGUI());
        buttonsPanel.add(freddyButton);

        JButton danButton = new JButton("Dan - Debit & Credit cards");
        danButton.addActionListener(e -> openDanGUI());
        buttonsPanel.add(danButton);

        JButton georgeButton = new JButton("George - Payments & Transfers");
        georgeButton.addActionListener(e -> openGeorgeGUI());
        buttonsPanel.add(georgeButton);

        add(buttonsPanel, BorderLayout.CENTER);

        //margine goala de 20px in jurul continutului
        ((JPanel) getContentPane()).setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setSize(450, 380);
        setLocationRelativeTo(null);
    }

    //=====================================================================================================
    // OPEN METHODS | ONE FOR EACH MEMBER
    //=====================================================================================================
    private void openLeonardGUI() {
        AccountsGUI.open();
    }

    private void openEduardGUI() {
        //datele lui Eduard sunt create in interiorul lui testing(), care deschide si fereastra
        //ATENTIE: MainWindow are EXIT_ON_CLOSE -> inchiderea ei inchide tot programul
        Testing_Interface.testing();
    }

    private void openFreddyGUI() {
        //constructorul lui Freddy face singur setVisible(true)
        PaymentUserInterface window = new PaymentUserInterface(PaymentList.sampleItems());
        //fereastra lui are EXIT_ON_CLOSE; o schimbam ca sa se inchida doar ea, nu tot programul
        window.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    private void openDanGUI() {
        //TODO Dan: listele de carduri sunt locale in CardTest.Test(), deci nu pot fi accesate de aici
        //dupa ce sunt expuse prin metode publice, inlocuieste linia de mai jos cu:
        //CardUserInterface window = new CardUserInterface(CardTest.getDebitCards(), CardTest.getCreditCards());
        //window.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        showNotConnected("Dan");
    }

    private void openGeorgeGUI() {
        //TODO George: listele sunt locale in Functions_Interface.testing(), deci nu pot fi accesate de aici
        //dupa ce sunt expuse prin metode publice, inlocuieste linia de mai jos cu:
        //Interface window = new Interface(Functions_Interface.getPayments(), Functions_Interface.getTransfers());
        //window.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        //window.setVisible(true);
        showNotConnected("George");
    }

    //=====================================================================================================
    // HELPER METHODS
    //=====================================================================================================
    private void showNotConnected(String memberName) {
        JOptionPane.showMessageDialog(this, memberName + "'s interface is not connected to the main menu yet.",
                "Not available", JOptionPane.INFORMATION_MESSAGE);
    }

    //=====================================================================================================
    // WINDOW DISPLAY | OPEN METHOD
    //=====================================================================================================
    public static void open() {
        SwingUtilities.invokeLater(() -> new MainGUI().setVisible(true));
    }
}
