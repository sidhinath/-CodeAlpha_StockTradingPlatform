import java.util.HashMap;

public class Portfolio {

    private HashMap<String, Integer> holdings;

    private HashMap<String, Double> purchasePrices;

    private double totalInvestment;

    public Portfolio() {

        holdings = new HashMap<>();

        purchasePrices = new HashMap<>();

        totalInvestment = 0;
    }

    public void buyStock(

            String stockName,

            int quantity,

            double price) {

        if (holdings.containsKey(stockName)) {

            int oldQuantity =

                    holdings.get(stockName);

            double oldPrice =

                    purchasePrices.get(stockName);

            double averagePrice =

                    ((oldQuantity * oldPrice)

                    + (quantity * price))

                    / (oldQuantity + quantity);

            purchasePrices.put(

                    stockName,

                    averagePrice);
        }

        else {

            purchasePrices.put(

                    stockName,

                    price);
        }

        holdings.put(

                stockName,

                holdings.getOrDefault(

                        stockName,

                        0)

                + quantity);

        totalInvestment +=

                quantity * price;
    }

    public boolean sellStock(

            String stockName,

            int quantity,

            double price) {

        if (!holdings.containsKey(

                stockName)) {

            return false;
        }

        int owned =

                holdings.get(stockName);

        if (quantity > owned) {

            return false;
        }

        owned -= quantity;

        if (owned == 0) {

            holdings.remove(stockName);

            purchasePrices.remove(stockName);
        }

        else {

            holdings.put(

                    stockName,

                    owned);
        }

        totalInvestment -=

                quantity *

                purchasePrices.get(stockName);

        return true;
    }

    public void displayPortfolio() {

        System.out.println();

        System.out.println(

        "===================================================");

        System.out.println(

        "YOUR PORTFOLIO");

        System.out.println(

        "---------------------------------------------------");

        if (holdings.isEmpty()) {

            System.out.println(

            "No stocks purchased.");

            return;
        }

        System.out.printf(

        "%-12s %-10s %-10s%n",

        "Stock",

        "Shares",

        "Bought At");

        System.out.println();

        for (String stock :

                holdings.keySet()) {

            System.out.printf(

            "%-12s %-10d ₹%.0f%n",

            stock,

            holdings.get(stock),

            purchasePrices.get(stock));
        }

        System.out.println(

        "---------------------------------------------------");

        System.out.println();
    }

    public double getInvestment() {

        return totalInvestment;
    }

    public int getCurrentHoldings() {

        return holdings.size();
    }

    public HashMap<String,Integer>

    getHoldings() {

        return holdings;
    }
}