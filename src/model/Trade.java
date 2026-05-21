package model;

public class Trade {

    private int tradeId;

    private int buyOrderId;
    private int sellOrderId;

    private int stockId;

    private int quantity;

    private double tradePrice;

    public Trade(int tradeId,
                 int buyOrderId,
                 int sellOrderId,
                 int stockId,
                 int quantity,
                 double tradePrice) {

        this.tradeId = tradeId;
        this.buyOrderId = buyOrderId;
        this.sellOrderId = sellOrderId;
        this.stockId = stockId;
        this.quantity = quantity;
        this.tradePrice = tradePrice;
    }

    public int getTradeId() {
        return tradeId;
    }

    public int getBuyOrderId() {
        return buyOrderId;
    }

    public int getSellOrderId() {
        return sellOrderId;
    }

    public int getStockId() {
        return stockId;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTradePrice() {
        return tradePrice;
    }
}