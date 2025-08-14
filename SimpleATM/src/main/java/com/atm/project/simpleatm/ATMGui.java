package com.atm.project.simpleatm;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ATMGui extends JFrame {
    private final BankAccount account;
    private boolean isAuthenticated = false;

    private JPasswordField pinField;
    private JLabel statusLabel;
    private JTextField amountField;

    public ATMGui() {
        account = new BankAccount(1000.0, 1234); // example PIN

        setTitle("Simple ATM");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initUI();

        setVisible(true);
    }

    private void initUI() {
        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel pinLabel = new JLabel("Enter PIN:");
        pinField = new JPasswordField();

        JButton loginButton = new JButton("Login");

        JLabel amountLabel = new JLabel("Amount:");
        amountField = new JTextField();

        JButton depositButton = new JButton("Deposit");
        JButton withdrawButton = new JButton("Withdraw");
        JButton balanceButton = new JButton("Check Balance");

        statusLabel = new JLabel("Please enter your PIN.");
        statusLabel.setForeground(Color.BLUE);

        loginButton.addActionListener(e -> handleLogin());
        depositButton.addActionListener(e -> handleDeposit());
        withdrawButton.addActionListener(e -> handleWithdraw());
        balanceButton.addActionListener(e -> handleCheckBalance());

        panel.add(pinLabel);
        panel.add(pinField);
        panel.add(loginButton);
        panel.add(new JLabel("")); // spacer

        panel.add(amountLabel);
        panel.add(amountField);
        panel.add(depositButton);
        panel.add(withdrawButton);
        panel.add(balanceButton);
        panel.add(new JLabel("")); // spacer
        panel.add(statusLabel);

        add(panel);
    }

    private void handleLogin() {
        try {
            char[] pinChars = pinField.getPassword();
            String pinString = new String(pinChars);
            int enteredPin = Integer.parseInt(pinString);
            
            if (account.verifyPin(enteredPin)) {
                isAuthenticated = true;
                statusLabel.setText("Login successful!");
                statusLabel.setForeground(new Color(0, 128, 0));
            } else {
                statusLabel.setText("Incorrect PIN!");
                statusLabel.setForeground(Color.RED);
            }
            
             // Clear the pinChars array after use
                java.util.Arrays.fill(pinChars, '0');
        
        } catch (NumberFormatException e) {
            statusLabel.setText("PIN must be a number.");
            statusLabel.setForeground(Color.RED);
        }
    }

    private void handleDeposit() {
        if (!isAuthenticated) {
            showLoginWarning();
            return;
        }

        try {
            double amount = Double.parseDouble(amountField.getText());
            if (account.deposit(amount)) {
                statusLabel.setText("Deposited: $" + amount);
                statusLabel.setForeground(new Color(0, 128, 0));
            } else {
                statusLabel.setText("Invalid deposit amount.");
                statusLabel.setForeground(Color.RED);
            }
        } catch (NumberFormatException e) {
            statusLabel.setText("Amount must be a number.");
            statusLabel.setForeground(Color.RED);
        }
    }

    private void handleWithdraw() {
        if (!isAuthenticated) {
            showLoginWarning();
            return;
        }

        try {
            double amount = Double.parseDouble(amountField.getText());
            if (account.withdraw(amount)) {
                statusLabel.setText("Withdrew: $" + amount);
                statusLabel.setForeground(new Color(0, 128, 0));
            } else {
                statusLabel.setText("Insufficient funds or invalid amount.");
                statusLabel.setForeground(Color.RED);
            }
        } catch (NumberFormatException e) {
            statusLabel.setText("Amount must be a number.");
            statusLabel.setForeground(Color.RED);
        }
    }

    private void handleCheckBalance() {
        if (!isAuthenticated) {
            showLoginWarning();
            return;
        }

        statusLabel.setText("Balance: $" + account.getBalance());
        statusLabel.setForeground(Color.BLUE);
    }

    private void showLoginWarning() {
        statusLabel.setText("Please login first.");
        statusLabel.setForeground(Color.RED);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ATMGui::new);
    }
}
