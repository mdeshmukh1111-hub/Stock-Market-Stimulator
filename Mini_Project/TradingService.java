public abstract class TradingService {
    public abstract void buyStock(User user, Market market, String symbol, int quantity) throws CustomException;

    public abstract void sellStock(User user, Market market, String symbol, int quantity) throws CustomException;
}

class SimpleTradingService extends TradingService {

    @Override
    public void buyStock(User user, Market market, String symbol, int quantity) throws CustomException {
        if (quantity <= 0) {
            throw new CustomException("Quantity must be greater than zero!");
        }

        Stock stock = market.findStock(symbol);

        if (stock == null) {
            throw new CustomException("Invalid stock symbol!");
        }

        double totalCost = stock.getPrice() * quantity;

        user.deductBalance(totalCost);
        user.getPortfolio().addStock(stock.getSymbol(), quantity, stock.getPrice());
        user.addTransaction(new BuyTransaction(stock.getSymbol(), quantity, stock.getPrice()));

        System.out.println("Stock bought successfully!");
        System.out.println("Total Amount: ₹" + totalCost);
    }

    @Override
    public void sellStock(User user, Market market, String symbol, int quantity) throws CustomException {
        if (quantity <= 0) {
            throw new CustomException("Quantity must be greater than zero!");
        }

        Stock stock = market.findStock(symbol);

        if (stock == null) {
            throw new CustomException("Invalid stock symbol!");
        }

        int ownedQuantity = user.getPortfolio().getOwnedQuantity(symbol);

        if (ownedQuantity < quantity) {
            throw new CustomException("You do not own enough shares to sell!");
        }

        double totalAmount = stock.getPrice() * quantity;

        user.getPortfolio().removeStock(symbol, quantity);
        user.addBalance(totalAmount);
        user.addTransaction(new SellTransaction(stock.getSymbol(), quantity, stock.getPrice()));

        System.out.println("Stock sold successfully!");
        System.out.println("Amount Received: $" + totalAmount);
    }
}