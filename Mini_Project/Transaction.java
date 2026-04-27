import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class Transaction {

    private String stockSymbol;
    private int quantity;
    private double price;
    private LocalDateTime timestamp; // stores date & time

    public Transaction(String stockSymbol, int quantity, double price) {
        this.stockSymbol = stockSymbol;
        this.quantity = quantity;
        this.price = price;
        this.timestamp = LocalDateTime.now(); // set current date & time
    }

    public String getStockSymbol() {
        return stockSymbol;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public double getTotalAmount() {
        return quantity * price;
    }

    // Format date & time nicely
    public String getFormattedTime() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        return timestamp.format(formatter);
    }

    // Abstract method (Polymorphism)
    public abstract void displayDetails();
}