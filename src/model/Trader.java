package model;

public class Trader {
    private int trader_id;
    private String name,email;
    private double balance;

    public Trader(int trader_id, String name, String email, double balance) {
        this.trader_id = trader_id;
        this.balance = balance;
        this.email = email;
        this.name = name;
    }

    public int getTraderId() {
        return trader_id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString(){
        return trader_id+" - "+name+" - Balance "+balance;
    }
}
