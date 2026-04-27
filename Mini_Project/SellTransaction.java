public class SellTransaction extends Transaction {

    public SellTransaction(String stockSymbol, int quantity, double price) {
        super(stockSymbol, quantity, price);
    }

    @Override
    public void displayDetails() {
        System.out.println("--------------------------------");
        System.out.println("Type           : SELL");
        System.out.println("Stock          : " + getStockSymbol());
        System.out.println("Quantity       : " + getQuantity());
        System.out.println("Price          : $" + getPrice());
        System.out.println("Total Amount   : $" + getTotalAmount());
        System.out.println("Date & Time    : " + getFormattedTime());
        System.out.println("--------------------------------");
    }
}
