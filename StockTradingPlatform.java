import java.util.*;

class Stock {
    String symbol;
    double price;

    public Stock(String symbol, double price) {
        this.symbol = symbol;
        this.price = price;
    }
}

class Transaction {
    String type; // BUY or SELL
    String stockSymbol;
    int quantity;
    double price;

    public Transaction(String type, String stockSymbol, int quantity, double price) {
        this.type = type;
        this.stockSymbol = stockSymbol;
        this.quantity = quantity;
        this.price = price;
    }

    public void display() {
        System.out.println(type + " | " + stockSymbol + " | Qty: " + quantity + " | Price: " + price);
    }
}

class User {
    String name;
    double balance;
    Map<String, Integer> portfolio = new HashMap<>();
    ArrayList<Transaction> transactions = new ArrayList<>();

    public User(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    public void buyStock(Stock stock, int quantity) {
        double totalCost = stock.price * quantity;

        if (balance >= totalCost) {
            balance -= totalCost;
            portfolio.put(stock.symbol, portfolio.getOrDefault(stock.symbol, 0) + quantity);
            transactions.add(new Transaction("BUY", stock.symbol, quantity, stock.price));
            System.out.println("Stock bought successfully!");
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    public void sellStock(Stock stock, int quantity) {
        int owned = portfolio.getOrDefault(stock.symbol, 0);

        if (owned >= quantity) {
            balance += stock.price * quantity;
            portfolio.put(stock.symbol, owned - quantity);
            transactions.add(new Transaction("SELL", stock.symbol, quantity, stock.price));
            System.out.println("Stock sold successfully!");
        } else {
            System.out.println("Not enough stock to sell!");
        }
    }

    public void showPortfolio() {
        System.out.println("\n---- Portfolio ----");
        for (String key : portfolio.keySet()) {
            System.out.println(key + " : " + portfolio.get(key));
        }
        System.out.println("Available Balance: " + balance);
    }

    public void showTransactions() {
        System.out.println("\n---- Transaction History ----");
        for (Transaction t : transactions) {
            t.display();
        }
    }
}

public class StockTradingPlatform {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Market Stocks
        ArrayList<Stock> market = new ArrayList<>();
        market.add(new Stock("TCS", 3500));
        market.add(new Stock("INFY", 1500));
        market.add(new Stock("RELIANCE", 2500));

        User user = new User("Investor", 100000);

        int choice;

        do {
            System.out.println("\n==== Stock Trading Platform ====");
            System.out.println("1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. View Transactions");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\n--- Market Data ---");
                    for (Stock s : market) {
                        System.out.println(s.symbol + " : ₹" + s.price);
                    }
                    break;

                case 2:
                    System.out.print("Enter stock symbol: ");
                    String buySymbol = sc.next();
                    System.out.print("Enter quantity: ");
                    int buyQty = sc.nextInt();

                    for (Stock s : market) {
                        if (s.symbol.equalsIgnoreCase(buySymbol)) {
                            user.buyStock(s, buyQty);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter stock symbol: ");
                    String sellSymbol = sc.next();
                    System.out.print("Enter quantity: ");
                    int sellQty = sc.nextInt();

                    for (Stock s : market) {
                        if (s.symbol.equalsIgnoreCase(sellSymbol)) {
                            user.sellStock(s, sellQty);
                        }
                    }
                    break;

                case 4:
                    user.showPortfolio();
                    break;

                case 5:
                    user.showTransactions();
                    break;

                case 0:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }
}
