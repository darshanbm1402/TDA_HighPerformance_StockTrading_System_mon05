package com.trading.model;

public class Portfolio {
    private int traderId;
    private String symbol;
    private int quantity;
    private double averagePrice;

    public Portfolio() { }

    public Portfolio( int traderId, String symbol,
                      int quantity, double averagePrice) {
        this.traderId = traderId;
        this.symbol = symbol;
        this.quantity = quantity;
        this.averagePrice = averagePrice;
    }

    public int getTraderId() {
        return traderId;
    }

    public void setTraderId(int traderId) {
        this.traderId = traderId;
    }

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getAveragePrice() {
        return averagePrice;
    }

    public void setAveragePrice(double averagePrice) {
        this.averagePrice = averagePrice;
    }

    @Override
    public String toString() {
        return "Trader ID: " + traderId + "\nStock: " + symbol +
               "\nQuantity: " + quantity + "\nAverage Price: ₹" + averagePrice;
    }
}