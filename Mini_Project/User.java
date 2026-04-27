import java.util.ArrayList;

public class User {
    private String username;
    private String password;
    private double balance;
    private Portfolio portfolio;
    private ArrayList<Transaction> transactions;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.balance = 100000.0;
        this.portfolio = new Portfolio();
        this.transactions = new ArrayList<>();
    }

    public String getUsername() {
        return username;
    }

    public boolean checkPassword(String password) {
        return this.password.equals(password);
    }

    public double getBalance() {
        return balance;
    }

    public Portfolio getPortfolio() {
        return portfolio;
    }

    public void deductBalance(double amount) throws CustomException {
        if (amount > balance) {
            throw new CustomException("Insufficient balance!");
        }
        balance -= amount;
    }

    public void addBalance(double amount) {
        balance += amount;
    }

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    public void viewTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        System.out.println("\n===== TRANSACTION HISTORY =====");
        for (Transaction transaction : transactions) {
            transaction.displayDetails(); // Polymorphism
        }
    }
}
