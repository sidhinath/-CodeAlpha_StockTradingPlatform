public class SessionStats {

    private int totalTransactions;

    private int stocksBought;

    private int stocksSold;

    public SessionStats() {

        totalTransactions = 0;

        stocksBought = 0;

        stocksSold = 0;
    }

    public void increaseTransactions() {

        totalTransactions++;
    }

    public void increaseBought() {

        stocksBought++;
    }

    public void increaseSold() {

        stocksSold++;
    }

    public int getTransactions() {

        return totalTransactions;
    }

    public int getStocksBought() {

        return stocksBought;
    }

    public int getStocksSold() {

        return stocksSold;
    }
}