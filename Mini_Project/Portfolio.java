import java.util.ArrayList;

public class Portfolio {
    private ArrayList<PortfolioItem> items;

    public Portfolio() {
        items = new ArrayList<>();
    }

    public void addStock(String symbol, int quantity, double buyingPrice) {
        for (PortfolioItem item : items) {
            if (item.getSymbol().equalsIgnoreCase(symbol)) {
                item.addQuantity(quantity, buyingPrice);
                return;
            }
        }

        items.add(new PortfolioItem(symbol, quantity, buyingPrice));
    }

    public void removeStock(String symbol, int quantity) throws CustomException {
        for (PortfolioItem item : items) {
            if (item.getSymbol().equalsIgnoreCase(symbol)) {
                if (item.getQuantity() < quantity) {
                    throw new CustomException("You do not own enough quantity to sell!");
                }

                item.reduceQuantity(quantity);

                if (item.getQuantity() == 0) {
                    items.remove(item);
                }
                return;
            }
        }

        throw new CustomException("Stock not found in your portfolio!");
    }

    public int getOwnedQuantity(String symbol) {
        for (PortfolioItem item : items) {
            if (item.getSymbol().equalsIgnoreCase(symbol)) {
                return item.getQuantity();
            }
        }
        return 0;
    }

    public void viewPortfolio(Market market) {
        if (items.isEmpty()) {
            System.out.println("Portfolio is empty.");
            return;
        }

        System.out.println("\n===== PORTFOLIO =====");

        double totalInvestment = 0;
        double currentValue = 0;

        for (PortfolioItem item : items) {
            Stock stock = market.findStock(item.getSymbol());

            double investment = item.getQuantity() * item.getAverageBuyingPrice();
            double value = item.getQuantity() * stock.getPrice();
            double profitLoss = value - investment;

            totalInvestment += investment;
            currentValue += value;

            System.out.println("Stock: " + item.getSymbol());
            System.out.println("Quantity: " + item.getQuantity());
            System.out.println("Average Buying Price: $" + item.getAverageBuyingPrice());
            System.out.println("Current Price: $" + stock.getPrice());
            System.out.println("Profit/Loss: $" + profitLoss);
            System.out.println("--------------------------");
        }

        System.out.println("Total Investment: $" + totalInvestment);
        System.out.println("Current Value: $" + currentValue);
        System.out.println("Net Profit/Loss: $" + (currentValue - totalInvestment));
    }
}

class PortfolioItem {
    private String symbol;
    private int quantity;
    private double averageBuyingPrice;

    public PortfolioItem(String symbol, int quantity, double buyingPrice) {
        this.symbol = symbol;
        this.quantity = quantity;
        this.averageBuyingPrice = buyingPrice;
    }

    public String getSymbol() {
        return symbol;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getAverageBuyingPrice() {
        return averageBuyingPrice;
    }

    public void addQuantity(int newQuantity, double buyingPrice) {
        double totalCost = (quantity * averageBuyingPrice) + (newQuantity * buyingPrice);
        quantity += newQuantity;
        averageBuyingPrice = totalCost / quantity;
    }

    public void reduceQuantity(int quantityToRemove) {
        quantity -= quantityToRemove;
    }
}
