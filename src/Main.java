import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Market market = new Market();

        User user = new User();

        SessionStats stats = new SessionStats();

        PortfolioLogger logger = new PortfolioLogger();

        UI.showBanner();

        while (true) {

            UI.showMenu();

            System.out.print("Choose option : ");

            int choice = sc.nextInt();

            // VIEW MARKET

            if (choice == 1) {

                market.displayMarket();
            }

            // BUY STOCK

            else if (choice == 2) {

                sc.nextLine();

                System.out.print(
                "Enter stock name : ");

                String stockName =
                sc.nextLine();

                System.out.print(
                "Enter quantity : ");

                int quantity =
                sc.nextInt();

                double price =
                market.getPrice(
                stockName);

                if (price == -1) {

                    System.out.println(
                    "\nStock not found.\n");
                }

                else {

                    user.getPortfolio()

                    .buyStock(

                    stockName,

                    quantity,

                    price);

                    System.out.println(

                    "\nStock purchased successfully.\n");

                    stats.increaseTransactions();

                    stats.increaseBought();

                    logger.save(

                    "Bought "

                    + quantity

                    + " "

                    + stockName);
                }
            }

            // VIEW PORTFOLIO

            else if (choice == 3) {

                user.getPortfolio()

                .displayPortfolio();
            }

            // SELL STOCK

            else if (choice == 4) {

                sc.nextLine();

                System.out.print(
                "Enter stock name : ");

                String stockName =
                sc.nextLine();

                System.out.print(
                "Enter quantity : ");

                int quantity =
                sc.nextInt();

                double price =
                market.getPrice(
                stockName);

                boolean sold =

                user.getPortfolio()

                .sellStock(

                stockName,

                quantity,

                price);

                if (sold) {

                    System.out.println(

                    "\nStock sold successfully.\n");

                    stats.increaseTransactions();

                    stats.increaseSold();

                    logger.save(

                    "Sold "

                    + quantity

                    + " "

                    + stockName);
                }

                else {

                    System.out.println(

                    "\nUnable to sell.\n");
                }
            }

            // PROFIT / LOSS

            else if (choice == 5) {

                double currentValue = 0;

                for (String stock :

                     user.getPortfolio()

                     .getHoldings()

                     .keySet()) {

                    int quantity =

                    user.getPortfolio()

                    .getHoldings()

                    .get(stock);

                    currentValue +=

                    quantity *

                    market.getPrice(
                    stock);
                }

                double investment =

                user.getPortfolio()

                .getInvestment();

                double profit =

                currentValue

                - investment;

                System.out.println();

                System.out.println(
                "===================================================");

                System.out.println(
                "PORTFOLIO ANALYSIS");

                System.out.println(
                "---------------------------------------------------");

                System.out.println(
                "Investment     : ₹"

                + Math.round(
                investment));

                System.out.println(
                "Current Value  : ₹"

                + Math.round(
                currentValue));

                if (profit > 0) {

                    System.out.println(
                    "Status         : PROFIT 📈");

                    System.out.println(
                    "Profit         : ₹"

                    + Math.round(
                    profit));
                }

                else if (profit < 0) {

                    System.out.println(
                    "Status         : LOSS 📉");

                    System.out.println(
                    "Loss           : ₹"

                    + Math.round(
                    Math.abs(
                    profit)));
                }

                else {

                    System.out.println(
                    "Status         : NO PROFIT / NO LOSS");
                }

                System.out.println(
                "---------------------------------------------------");

                System.out.println();
            }

            // EXIT

            else if (choice == 6) {

                System.out.println();

                System.out.println(
                "===================================================");

                System.out.println(
                "SESSION SUMMARY");

                System.out.println(
                "---------------------------------------------------");

                System.out.println(
                "Transactions      : "

                + stats.getTransactions());

                System.out.println(
                "Stocks Bought     : "

                + stats.getStocksBought());

                System.out.println(
                "Stocks Sold       : "

                + stats.getStocksSold());

                System.out.println(
                "Current Holdings  : "

                + user.getPortfolio()

                .getCurrentHoldings());

                System.out.println(
                "---------------------------------------------------");

                UI.showExit();

                break;
            }

            // INVALID OPTION

            else {

                System.out.println();

                System.out.println(
                "Invalid option.");

                System.out.println();
            }
        }

        sc.close();
    }
}