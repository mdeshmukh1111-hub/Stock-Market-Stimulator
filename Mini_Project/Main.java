import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Market market = new Market();
        AuthService authService = new SimpleAuthService();
        TradingService tradingService = new SimpleTradingService();

        User loggedInUser = null;

        market.loadDefaultStocks();

        while (true) {
            System.out.println("\n===== STOCK MARKET SIMULATOR =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            try {
                if (choice == 1) {
                    System.out.print("Enter username: ");
                    String username = sc.nextLine();

                    System.out.print("Enter password: ");
                    String password = sc.nextLine();

                    authService.register(username, password);
                    System.out.println("Registration successful!");

                } else if (choice == 2) {
                    System.out.print("Enter username: ");
                    String username = sc.nextLine();

                    System.out.print("Enter password: ");
                    String password = sc.nextLine();

                    loggedInUser = authService.login(username, password);
                    System.out.println("Login successful! Welcome " + loggedInUser.getUsername());

                    userMenu(sc, loggedInUser, market, tradingService);

                } else if (choice == 3) {
                    System.out.println("Thank you for using Stock Market Simulator!");
                    break;

                } else {
                    System.out.println("Invalid choice!");
                }

            } catch (CustomException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        sc.close();
    }

    public static void userMenu(Scanner sc, User user, Market market, TradingService tradingService) {
        while (true) {
            System.out.println("\n===== USER MENU =====");
            System.out.println("1. View Available Stocks");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. View Transaction History");
            System.out.println("6. Check Balance");
            System.out.println("7. Update Stock Prices");
            System.out.println("8. Logout");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            try {
                if (choice == 1) {
                    market.viewStocks();

                } else if (choice == 2) {
                    System.out.print("Enter stock symbol: ");
                    String symbol = sc.nextLine();

                    System.out.print("Enter quantity: ");
                    int quantity = sc.nextInt();

                    tradingService.buyStock(user, market, symbol, quantity);

                } else if (choice == 3) {
                    System.out.print("Enter stock symbol: ");
                    String symbol = sc.nextLine();

                    System.out.print("Enter quantity: ");
                    int quantity = sc.nextInt();

                    tradingService.sellStock(user, market, symbol, quantity);

                } else if (choice == 4) {
                    user.getPortfolio().viewPortfolio(market);

                } else if (choice == 5) {
                    user.viewTransactions();

                } else if (choice == 6) {
                    System.out.println("Current Balance: $" + user.getBalance());

                } else if (choice == 7) {
                    market.updateStockPrices();
                    System.out.println("Stock prices updated successfully!");

                } else if (choice == 8) {
                    System.out.println("Logged out successfully.");
                    break;

                } else {
                    System.out.println("Invalid choice!");
                }

            } catch (CustomException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
