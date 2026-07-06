import java.util.ArrayList;
import java.util.Random;

public class Market {

    private ArrayList<Stock> stocks;

    private Random random;

    public Market() {

        stocks = new ArrayList<>();

        random = new Random();

        loadStocks();
    }

    private void loadStocks() {

        stocks.add(

        new Stock(

        "TCS",

        3800));

        stocks.add(

        new Stock(

        "Infosys",

        1550));

        stocks.add(

        new Stock(

        "Reliance",

        2950));

        stocks.add(

        new Stock(

        "HDFC",

        1800));
    }

    private void updatePrices() {

        for (Stock stock : stocks) {

            double percent =

            random.nextDouble(

            0.95,

            1.05);

            double newPrice =

            stock.getPrice()

            * percent;

            stock.setPrice(

            Math.round(

            newPrice));
        }
    }

    public void displayMarket() {

        updatePrices();

        System.out.println();

        System.out.println(

        "CURRENT MARKET");

        System.out.println(

        "----------------------");

        for (Stock stock : stocks) {

            System.out.println(

            stock.getName()

            + " : ₹"

            + stock.getPrice());
        }

        System.out.println();
    }

    public double getPrice(

            String stockName) {

        for (Stock stock : stocks) {

            if (stock.getName()

            .equalsIgnoreCase(

            stockName)) {

                return stock.getPrice();
            }
        }

        return -1;
    }
}