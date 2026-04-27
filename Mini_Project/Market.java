import java.util.ArrayList;
import java.util.Random;

public class Market {
    private ArrayList<Stock> stocks;

    public Market() {
        stocks = new ArrayList<>();
    }

    public void loadDefaultStocks() {
        stocks.add(new Stock("TCS", "Tata Consultancy Services", 3500));
        stocks.add(new Stock("INFY", "Infosys", 1500));
        stocks.add(new Stock("RELIANCE", "Reliance Industries", 2800));
        stocks.add(new Stock("HDFC", "HDFC Bank", 1650));
        stocks.add(new Stock("WIPRO", "Wipro", 450));
    }

    public void viewStocks() {
        System.out.println("\n===== AVAILABLE STOCKS =====");
        for (Stock stock : stocks) {
            stock.displayStock();
        }
    }

    public Stock findStock(String symbol) {
        for (Stock stock : stocks) {
            if (stock.getSymbol().equalsIgnoreCase(symbol)) {
                return stock;
            }
        }
        return null;
    }

    public void updateStockPrices() {
        Random random = new Random();

        for (Stock stock : stocks) {
            double change = -100 + random.nextInt(201);
            double newPrice = stock.getPrice() + change;

            if (newPrice < 1) {
                newPrice = 1;
            }

            stock.setPrice(newPrice);
        }
    }
}
