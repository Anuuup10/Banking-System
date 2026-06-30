package MainFile;

import java.util.LinkedList;
import javax.swing.JFrame;

public class Main {
    public static void main(String[] args) {
        /*
        Part 1 testing code

        Account account1 = new Account("Jeffrey", "Ting", 1, 2000);
        Account account2 = new Account("Hiran", "Patel", 2, 1000);

        System.out.println(account1.getBalance());
        System.out.println(account2.getBalance());

        account1.deposit(250);
        System.out.println(account1.getBalance());

        account2.withdraw(500);
        System.out.println(account2.getBalance());

        Transaction t = new Transaction();
        t.transfer(account1, account2, 250);

        System.out.println(account1.getBalance());
        System.out.println(account2.getBalance());
        */

        String file = "Accounts.csv";

        /*
        Part 2 testing code

        LinkedList<Account> accounts = new LinkedList<Account>();
        ReadAccounts readAccounts = new ReadAccounts(file);

        LinkedList<String> firstnames = readAccounts.getFirstNames();
        LinkedList<String> lastNames = readAccounts.getLastNames();
        LinkedList<Integer> accountList = readAccounts.getAccounts();
        LinkedList<Integer> balanceList = readAccounts.getBalanced();

        for (int i = 0; i < firstnames.size(); i++) {
            accounts.add(new Account(firstnames.get(i), lastNames.get(i), accountList.get(i), balanceList.get(i)));
        }

        System.out.println(accounts.get(0).getBalance());
        accounts.get(0).deposit(250);
        System.out.println(accounts.get(0).getBalance());

        Transaction t = new Transaction();
        t.transfer(accounts.get(0), accounts.get(1), 50);
        System.out.println(accounts.get(0).getBalance());
        System.out.println(accounts.get(1).getBalance());
        */

        LinkedList<Account> accounts = new LinkedList<Account>();
        ReadAccounts readAccounts = new ReadAccounts(file);

        LinkedList<String> firstnames = readAccounts.getFirstNames();
        LinkedList<String> lastNames = readAccounts.getLastNames();
        LinkedList<Integer> accountList = readAccounts.getAccounts();
        LinkedList<Integer> balanceList = readAccounts.getBalance();

        for (int i = 0; i < firstnames.size(); i++) {
            accounts.add(new Account(firstnames.get(i), lastNames.get(i), accountList.get(i), balanceList.get(i)));
        }

        GUI gui = new GUI(accounts);
        gui.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        gui.setSize(985, 720);
        gui.setVisible(true);
    }
}