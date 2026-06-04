package com.trading.model;

public class Order {
    private int orderId;
    private int traderId;
    private int quantity;
    private double price;
    private String symbol;
    private String orderType;
    private String status;

    public Order() { }

    public Order( int orderId, int traderId, String symbol, int quantity, 
    			  double price, String orderType, String status) {
        this.orderId = orderId;
        this.traderId = traderId;
        this.symbol = symbol;
        this.quantity = quantity;
        this.price = price;
        this.orderType = orderType;
        this.status = status;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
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

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getOrderType() {
        return orderType;
    }

    public void setOrderType(String orderType) {
        this.orderType = orderType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Order ID: " + orderId + "\nTrader ID: " + traderId + "\nSymbol: " + symbol +
               "\nQuantity: " + quantity + "\nPrice: ₹" + price + "\nType: " + orderType + "\nStatus: " + status;
    }
}