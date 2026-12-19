import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class StockTradingPlatform {

    static class Stock {
        String symbol;
        double price;

        Stock(String symbol, double price) {
            this.symbol = symbol;
            this.price = price;
        }
    }

    static class Portfolio {
        double cash;
        Map<String, Integer> holdings = new HashMap<>();

        Portfolio(double cash) {
            this.cash = cash;
        }

        void buy(Stock stock, int shares) {
            double cost = stock.price * shares;
            if (shares <= 0 || cost > cash) {
                System.out.println("Cannot buy. Check share count or cash.");
                return;
            }
            cash -= cost;
            holdings.put(stock.symbol, holdings.getOrDefault(stock.symbol, 0) + shares);
            System.out.println("Bought " + shares + " " + stock.symbol + " for $" + cost);
        }

        void sell(Stock stock, int shares) {
            int owned = holdings.getOrDefault(stock.symbol, 0);
            if (shares <= 0 || shares > owned) {
                System.out.println("Cannot sell. Not enough shares.");
                return;
            }
            double revenue = stock.price * shares;
            cash += revenue;
            holdings.put(stock.symbol, owned - shares);
            System.out.println("Sold " + shares + " " + stock.symbol + " for $" + revenue);
        }

        void showPortfolio(Map<String, Stock> market) {
            System.out.println("\nCash Balance: $" + cash);
            double totalValue = cash;
            System.out.println("Holdings:");
            for (Map.Entry<String, Integer> entry : holdings.entrySet()) {
                int qty = entry.getValue();
                if (qty > 0) {
                    double price = market.get(entry.getKey()).price;
                    double value = qty * price;
                    totalValue += value;
                    System.out.println("  " + entry.getKey() + ": " + qty + " shares at $" + price + " = $" + value);
                }
            }
            System.out.println("Total Portfolio Value: $" + totalValue);
        }

        void saveToFile(Map<String, Stock> market) {
            try (PrintWriter out = new PrintWriter(new FileWriter("portfolio.txt"))) {
                out.println("Cash: $" + cash);
                for (Map.Entry<String, Integer> entry : holdings.entrySet()) {
                    if (entry.getValue() > 0) {
                        out.println(entry.getKey() + ": " + entry.getValue() + " shares");
                    }
                }
                System.out.println("Saved summary to portfolio.txt");
            } catch (IOException e) {
                System.out.println("Error saving file: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map<String, Stock> market = new LinkedHashMap<>();
        market.put("AAPL", new Stock("AAPL", 190.00));
        market.put("GOOGL", new Stock("GOOGL", 175.00));
        market.put("MSFT", new Stock("MSFT", 420.00));

        Portfolio portfolio = new Portfolio(1000.00);

        while (true) {
            System.out.println("\n1. View Market  2. Buy  3. Sell  4. Portfolio  5. Save & Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();

            if (choice == 1) {
                System.out.println("\n--- Market Prices ---");
                for (Stock s : market.values()) {
                    System.out.println(s.symbol + ": $" + s.price);
                }
            } else if (choice == 2 || choice == 3) {
                System.out.print("Enter symbol (AAPL, GOOGL, MSFT): ");
                String sym = scanner.next().toUpperCase();
                Stock stock = market.get(sym);
                if (stock == null) {
                    System.out.println("Unknown stock.");
                    continue;
                }
                System.out.print("Enter number of shares: ");
                int qty = scanner.nextInt();
                if (choice == 2) {
                    portfolio.buy(stock, qty);
                } else {
                    portfolio.sell(stock, qty);
                }
            } else if (choice == 4) {
                portfolio.showPortfolio(market);
            } else if (choice == 5) {
                portfolio.saveToFile(market);
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
        scanner.close();
    }
}
