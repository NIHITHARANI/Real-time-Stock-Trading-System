package model;

public class Stock {
    private int stock_id;
    private String stock_symbol,company_name;
    private double current_price;

    public Stock(int stock_id, String stock_symbol, String company_name, double current_price) {
        this.stock_id = stock_id;
        this.stock_symbol = stock_symbol;
        this.company_name = company_name;
        this.current_price = current_price;
    }

    public int getStockId() {
        return stock_id;
    }

    public String getCompany_name() {
        return company_name;
    }

    public String getStockSymbol() {
        return stock_symbol;
    }

    public double getCurrent_price() {
        return current_price;
    }

}
