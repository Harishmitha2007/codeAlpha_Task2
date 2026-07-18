import java.util.Scanner;

public class StockTrading{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String stockName = "TCS";
        double stockPrice = 3500.0;

        double balance = 100000;
        int sharesOwned = 0;
        double totalInvestment = 0;

        int choice;

        do {
            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("1. View Market Data");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nStock Name : " + stockName);
                    System.out.println("Current Price : ₹" + stockPrice);
                    break;

                case 2:
                    System.out.print("Enter number of shares to buy: ");
                    int buy = sc.nextInt();

                    double cost = buy * stockPrice;

                    if (cost <= balance) {
                        balance -= cost;
                        sharesOwned += buy;
                        totalInvestment += cost;
                        System.out.println("Stock purchased successfully.");
                    } else {
                        System.out.println("Insufficient balance.");
                    }
                    break;

                case 3:
                    System.out.print("Enter number of shares to sell: ");
                    int sell = sc.nextInt();

                    if (sell <= sharesOwned) {
                        balance += sell * stockPrice;
                        sharesOwned -= sell;
                        System.out.println("Stock sold successfully.");
                    } else {
                        System.out.println("You don't own enough shares.");
                    }
                    break;

                case 4:
                    double currentValue = sharesOwned * stockPrice;
                    double profitLoss = currentValue - totalInvestment;

                    System.out.println("\n===== PORTFOLIO =====");
                    System.out.println("Balance : ₹" + balance);
                    System.out.println("Shares Owned : " + sharesOwned);
                    System.out.println("Investment : ₹" + totalInvestment);
                    System.out.println("Current Value : ₹" + currentValue);
                    System.out.println("Profit/Loss : ₹" + profitLoss);
                    break;

                case 5:
                    System.out.println("Thank you for using Stock Trading Platform.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        sc.close();
    }
}