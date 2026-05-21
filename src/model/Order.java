package model;

public class Order {
    private int order_id;
    private int trader_id;
    private String stock_symbol;
    private OrderSide side;

    private int quantity;
    private double price;
    private OrderStatus status;
    private long timestamp;

    public Order(int traderId, int orderId, int i, String sell, int quantity, int price, String pending) {
        this.trader_id = traderId;
        this.order_id = order_id;
        this.stock_symbol = stock_symbol;
        this.side = side;
        this.quantity = quantity;
        this.price = price;
        this.status = OrderStatus.PENDING;
        this.timestamp = System.currentTimeMillis();
    }

    public int getOrder_id() {
        return order_id;
    }

    public int getTrader_id() {
        return trader_id;
    }

    public String getStock_symbol() {
        return stock_symbol;
    }

    public OrderSide getSide() {
        return side;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public long getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + order_id +
                ", trader=" + trader_id +
                ", stock='" + stock_symbol + '\'' +
                ", side=" + side +
                ", qty=" + quantity +
                ", price=" + price +
                '}';
    }
}
