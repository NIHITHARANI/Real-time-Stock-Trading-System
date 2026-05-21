package model;

public class Portfolio {

    private int portfolioId;

    private int traderId;

    private int stockId;

    private int quantity;

    private double avgBuyPrice;

    public Portfolio(int portfolioId,
                     int traderId,
                     int stockId,
                     int quantity,
                     double avgBuyPrice) {

        this.portfolioId = portfolioId;
        this.traderId = traderId;
        this.stockId = stockId;
        this.quantity = quantity;
        this.avgBuyPrice = avgBuyPrice;
    }

    public int getPortfolioId() {
        return portfolioId;
    }

    public int getTraderId() {
        return traderId;
    }

    public int getStockId() {
        return stockId;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getAvgBuyPrice() {
        return avgBuyPrice;
    }
}