import model.*;

import java.util.ArrayList;
import java.util.List;

public class Main {

  public static void main(String[] args) {

    List<Trader> traders = new ArrayList<>();

    List<Stock> stocks = new ArrayList<>();

    List<Order> orders = new ArrayList<>();

    List<Trade> trades = new ArrayList<>();

    List<Portfolio> portfolios = new ArrayList<>();

    traders.add(new Trader(1, "Rahul", "rahul@gmail.com", 100000));

    traders.add(new Trader(2, "Priya", "priya@gmail.com", 120000));

    stocks.add(new Stock(101, "TCS", "Tata Consultancy Services", 3500));

    orders.add(new Order(1, 1, 101, "BUY", 50, 3500, "PENDING"));

    orders.add(new Order(2, 2, 101, "SELL", 50, 3490, "PENDING"));

    trades.add(new Trade(1, 1, 2, 101, 50, 349));


    portfolios.add(new Portfolio(1, 1, 101, 50, 3490));


    System.out.println("MOST TRADED STOCKS");
    for (Stock stock : stocks) {
      int totalVolume = 0;
      for (Trade trade : trades) {
        if (trade.getStockId() == stock.getStockId()) {
          totalVolume += trade.getQuantity();
        }
      }
      System.out.println(stock.getStockSymbol() + " -> "+ totalVolume);
    }

    System.out.println();

    System.out.println("TOP TRADERS BY PROFIT");
    for (Trader trader : traders) {
      double profit = 0;
      for (Portfolio portfolio : portfolios) {
        if (portfolio.getTraderId() == trader.getTraderId()) {
          for (Trade trade : trades) {
            if (trade.getStockId() == portfolio.getStockId()) {
              profit += (trade.getTradePrice() - portfolio.getAvgBuyPrice()) * trade.getQuantity();
            }
          }
        }
      }

      System.out.println(trader.getName() + " -> Profit: "+ profit);
    }
  }
}