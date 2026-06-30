package MainFile;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileWriter;
import java.io.IOException;
import java.util.LinkedList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class GUI extends JFrame {
    private Transaction transferObject = new Transaction();
    private StringBuilder sbAllData = new StringBuilder();
    private LinkedList<Account> globalAccounts;
    private String file = "Accounts.csv";

    private JLabel showAllData;
    private JButton showAllButton;
    private JButton depositButton;
    private JButton withdrawButton;
    private JButton transferButton;
    private JButton addAccountButton;

    private JTextField accDeposit;
    private JTextField accWithdraw;
    private JTextField acc1Transfer;
    private JTextField acc2Transfer;
    private JTextField depositInput;
    private JTextField withdrawInput;
    private JTextField transferAmount;

    private JTextField newFirstName;
    private JTextField newLastName;
    private JTextField newAccountNumber;
    private JTextField newBalance;

    private JTextArea accountDisplay;
    private JLabel statusLabel;

    public GUI(LinkedList<Account> accounts) {
        super("Banking System");
        setLayout(null);
        getContentPane().setBackground(new Color(236, 241, 248));
        globalAccounts = accounts;

        buildAllData();
        createHeader();
        createAccountPanel();
        createDepositPanel();
        createWithdrawPanel();
        createTransferPanel();

        HandlerClass handler = new HandlerClass();
        showAllButton.addActionListener(handler);
        depositButton.addActionListener(handler);
        withdrawButton.addActionListener(handler);
        transferButton.addActionListener(handler);
        addAccountButton.addActionListener(handler);
    }

    private void createHeader() {
        JLabel title = new JLabel("Banking System Dashboard");
        title.setBounds(35, 20, 520, 40);
        title.setFont(new Font("Segoe UI", Font.BOLD, 30));
        title.setForeground(new Color(24, 43, 77));
        add(title);

        statusLabel = new JLabel("Ready. Choose an action to manage the loaded accounts.");
        statusLabel.setBounds(38, 62, 850, 28);
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        statusLabel.setForeground(new Color(70, 86, 110));
        add(statusLabel);
    }

    private void createAccountPanel() {
        JPanel panel = createPanel(35, 105, 895, 260, "Account Records");
        add(panel);

        showAllButton = createButton("Show All Accounts", new Color(38, 132, 255));
        showAllButton.setBounds(705, 22, 160, 35);
        panel.add(showAllButton);

        showAllData = new JLabel("Click Show All Accounts to display the CSV account data.");
        showAllData.setBounds(25, 58, 660, 25);
        showAllData.setForeground(new Color(80, 95, 121));
        showAllData.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        panel.add(showAllData);

        addSmallLabel(panel, "First Name", 25, 85);
        newFirstName = createInput("First name");
        newFirstName.setBounds(25, 108, 130, 32);
        panel.add(newFirstName);

        addSmallLabel(panel, "Last Name", 170, 85);
        newLastName = createInput("Last name");
        newLastName.setBounds(170, 108, 130, 32);
        panel.add(newLastName);

        addSmallLabel(panel, "Account No", 315, 85);
        newAccountNumber = createInput("55");
        newAccountNumber.setBounds(315, 108, 110, 32);
        panel.add(newAccountNumber);

        addSmallLabel(panel, "Balance", 440, 85);
        newBalance = createInput("1000");
        newBalance.setBounds(440, 108, 110, 32);
        panel.add(newBalance);

        addAccountButton = createButton("Add Account", new Color(0, 135, 90));
        addAccountButton.setBounds(570, 108, 150, 32);
        panel.add(addAccountButton);

        accountDisplay = new JTextArea();
        accountDisplay.setEditable(false);
        accountDisplay.setFont(new Font("Consolas", Font.PLAIN, 14));
        accountDisplay.setForeground(new Color(23, 43, 77));
        accountDisplay.setBackground(new Color(248, 250, 252));
        accountDisplay.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(accountDisplay);
        scrollPane.setBounds(25, 150, 840, 75);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(210, 218, 230)));
        panel.add(scrollPane);
    }

    private void createDepositPanel() {
        JPanel panel = createPanel(35, 390, 280, 250, "Deposit");
        add(panel);

        addSmallLabel(panel, "Account Number", 25, 58);
        accDeposit = createInput("11");
        accDeposit.setBounds(25, 82, 230, 35);
        panel.add(accDeposit);

        addSmallLabel(panel, "Amount", 25, 128);
        depositInput = createInput("100");
        depositInput.setBounds(25, 152, 230, 35);
        panel.add(depositInput);

        depositButton = createButton("Deposit", new Color(54, 179, 126));
        depositButton.setBounds(25, 200, 230, 34);
        panel.add(depositButton);
    }

    private void createWithdrawPanel() {
        JPanel panel = createPanel(345, 390, 280, 250, "Withdraw");
        add(panel);

        addSmallLabel(panel, "Account Number", 25, 58);
        accWithdraw = createInput("22");
        accWithdraw.setBounds(25, 82, 230, 35);
        panel.add(accWithdraw);

        addSmallLabel(panel, "Amount", 25, 128);
        withdrawInput = createInput("50");
        withdrawInput.setBounds(25, 152, 230, 35);
        panel.add(withdrawInput);

        withdrawButton = createButton("Withdraw", new Color(255, 153, 31));
        withdrawButton.setBounds(25, 200, 230, 34);
        panel.add(withdrawButton);
    }

    private void createTransferPanel() {
        JPanel panel = createPanel(655, 390, 275, 250, "Transfer");
        add(panel);

        addSmallLabel(panel, "From Account", 25, 52);
        acc1Transfer = createInput("33");
        acc1Transfer.setBounds(25, 74, 105, 34);
        panel.add(acc1Transfer);

        addSmallLabel(panel, "To Account", 145, 52);
        acc2Transfer = createInput("44");
        acc2Transfer.setBounds(145, 74, 105, 34);
        panel.add(acc2Transfer);

        addSmallLabel(panel, "Amount", 25, 126);
        transferAmount = createInput("250");
        transferAmount.setBounds(25, 150, 225, 35);
        panel.add(transferAmount);

        transferButton = createButton("Transfer", new Color(101, 84, 192));
        transferButton.setBounds(25, 200, 225, 34);
        panel.add(transferButton);
    }

    private JPanel createPanel(int x, int y, int width, int height, String titleText) {
        JPanel panel = new JPanel(null);
        panel.setBounds(x, y, width, height);
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(209, 216, 229)),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)));

        JLabel title = new JLabel(titleText);
        title.setBounds(25, 18, width - 50, 25);
        title.setForeground(new Color(24, 43, 77));
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        panel.add(title);

        return panel;
    }

    private JTextField createInput(String text) {
        JTextField input = new JTextField(text);
        input.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        input.setForeground(new Color(24, 43, 77));
        input.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(190, 200, 215)),
                BorderFactory.createEmptyBorder(3, 9, 3, 9)));

        return input;
    }

    private JButton createButton(String text, Color background) {
        JButton button = new JButton(text);
        button.setBackground(background);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));

        return button;
    }

    private void addSmallLabel(JPanel panel, String text, int x, int y) {
        JLabel label = new JLabel(text);
        label.setBounds(x, y, 150, 22);
        label.setFont(new Font("Segoe UI", Font.BOLD, 12));
        label.setForeground(new Color(80, 95, 121));
        panel.add(label);
    }

    private void buildAllData() {
        sbAllData.setLength(0);
        sbAllData.append(String.format("%-15s %-15s %-15s %-10s%n",
                "First Name", "Last Name", "Account No", "Balance"));
        sbAllData.append("-------------------------------------------------------------\n");

        for (Account account : globalAccounts) {
            sbAllData.append(String.format("%-15s %-15s %-15d Rs. %-7d%n",
                    account.getFirstName(),
                    account.getLastName(),
                    account.getAccountNum(),
                    account.getBalance()));
        }
    }

    private Account findAccount(int accountNumber) {
        for (Account account : globalAccounts) {
            if (account.getAccountNum() == accountNumber) {
                return account;
            }
        }

        return null;
    }

    private int readNumber(JTextField field) {
        return Integer.parseInt(field.getText().trim());
    }

    private void refreshDisplay() {
        buildAllData();
        accountDisplay.setText(sbAllData.toString());
    }

    private void saveAccountToFile(String firstName, String lastName, int accountNumber, int balance) {
        try {
            FileWriter writer = new FileWriter(file, true);
            writer.write(firstName + "," + lastName + "," + accountNumber + "," + balance + "\n");
            writer.close();
        } catch (IOException ex) {
            statusLabel.setText("Account added, but it could not be saved to Accounts.csv.");
        }
    }

    private class HandlerClass implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                if (e.getSource() == showAllButton) {
                    showAllData.setText("All accounts loaded from Accounts.csv are shown below.");
                    refreshDisplay();
                    statusLabel.setText("Account list refreshed.");
                }

                if (e.getSource() == addAccountButton) {
                    String firstName = newFirstName.getText().trim();
                    String lastName = newLastName.getText().trim();
                    int accountNumber = readNumber(newAccountNumber);
                    int balance = readNumber(newBalance);

                    if (firstName.length() > 0
                            && lastName.length() > 0
                            && balance >= 0
                            && findAccount(accountNumber) == null) {

                        globalAccounts.add(new Account(firstName, lastName, accountNumber, balance));
                        saveAccountToFile(firstName, lastName, accountNumber, balance);
                        refreshDisplay();

                        statusLabel.setText("Added account " + accountNumber + " for "
                                + firstName + " " + lastName + ".");
                    } else {
                        statusLabel.setText("Add account failed. Check the name, unique account number, and balance.");
                    }
                }

                if (e.getSource() == depositButton) {
                    Account account = findAccount(readNumber(accDeposit));
                    int amount = readNumber(depositInput);

                    if (account != null && amount > 0) {
                        account.deposit(amount);
                        refreshDisplay();

                        statusLabel.setText("Deposited GBP " + amount
                                + " into account " + account.getAccountNum() + ".");
                    } else {
                        statusLabel.setText("Deposit failed. Check the account number and amount.");
                    }
                }

                if (e.getSource() == withdrawButton) {
                    Account account = findAccount(readNumber(accWithdraw));
                    int amount = readNumber(withdrawInput);

                    if (account != null && amount > 0 && account.getBalance() >= amount) {
                        account.withdraw(amount);
                        refreshDisplay();

                        statusLabel.setText("Withdrew GBP " + amount
                                + " from account " + account.getAccountNum() + ".");
                    } else {
                        statusLabel.setText("Withdraw failed. Check account number, amount, and available balance.");
                    }
                }

                if (e.getSource() == transferButton) {
                    Account source = findAccount(readNumber(acc1Transfer));
                    Account destination = findAccount(readNumber(acc2Transfer));
                    int amount = readNumber(transferAmount);

                    if (source != null
                            && destination != null
                            && amount > 0
                            && source.getBalance() >= amount) {

                        transferObject.transfer(source, destination, amount);
                        refreshDisplay();

                        statusLabel.setText("Transferred GBP " + amount + " from "
                                + source.getAccountNum() + " to "
                                + destination.getAccountNum() + ".");
                    } else {
                        statusLabel.setText("Transfer failed. Check both accounts, amount, and source balance.");
                    }
                }
            } catch (NumberFormatException ex) {
                statusLabel.setText("Please enter numbers only for account numbers and amounts.");
            }
        }
    }
}