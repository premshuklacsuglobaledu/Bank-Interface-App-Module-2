  import javax.swing.*;
import java.awt.*;

public class BankGUI extends JFrame {

    // Inner class for bank account logic
    static class BankAccount {
        private double balance;

        public BankAccount(double balance) {
            this.balance = balance;
        }

        public void deposit(double amount) {
            balance += amount;
        }

        public boolean withdraw(double amount) {
            if (amount > balance) return false;
            balance -= amount;
            return true;
        }

        public double getBalance() {
            return balance;
        }
    }

    private BankAccount account = new BankAccount(0.0);
    private JTextField amountField;
    private JLabel balanceLabel;

    public BankGUI() {
        super("Bank Balance Application");

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));

        panel.add(new JLabel("Enter Amount:"));
        amountField = new JTextField();
        panel.add(amountField);

        JButton depositButton = new JButton("Deposit");
        JButton withdrawButton = new JButton("Withdraw");
        JButton showButton = new JButton("Show Balance");
        JButton exitButton = new JButton("Exit");

        panel.add(depositButton);
        panel.add(withdrawButton);
        panel.add(showButton);
        panel.add(exitButton);

        balanceLabel = new JLabel("Balance: $0.00");
        panel.add(balanceLabel);

        add(panel);

        // Button actions
        depositButton.addActionListener(e -> {
            double amount = getAmount();
            if (amount > 0) {
                account.deposit(amount);
                amountField.setText("");
                updateBalance();
            } else {
                JOptionPane.showMessageDialog(this, "Enter a valid amount!");
            }
        });

        withdrawButton.addActionListener(e -> {
            double amount = getAmount();
            if (amount > 0) {
                if (!account.withdraw(amount)) {
                    JOptionPane.showMessageDialog(this, "Insufficient funds!");
                }
                amountField.setText("");
                updateBalance();
            } else {
                JOptionPane.showMessageDialog(this, "Enter a valid amount!");
            }
        });

        showButton.addActionListener(e -> updateBalance());

        exitButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                    String.format("Final Balance: $%.2f", account.getBalance()));
            System.exit(0);
        });

        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private double getAmount() {
        try {
            return Double.parseDouble(amountField.getText());
        } catch (Exception e) {
            return -1;
        }
    }

    private void updateBalance() {
        balanceLabel.setText(String.format("Balance: $%.2f", account.getBalance()));
    }
}
