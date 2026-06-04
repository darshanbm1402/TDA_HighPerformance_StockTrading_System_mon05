package com.trading.model;

public class Trade {
    private int tradeId;
    private String symbol;
    private int quantity;
    private double price;
    private String buyer;
    private String seller;

    public Trade() { }

    public Trade( int tradeId, String symbol,
                  int quantity, double price,
                  String buyer, String seller) {
        this.tradeId = tradeId;
        this.symbol = symbol;
        this.quantity = quantity;
        this.price = price;
        this.buyer = buyer;
        this.seller = seller;
    }

    public int getTradeId() {
        return tradeId;
    }

    public void setTradeId(int tradeId) {
        this.tradeId = tradeId;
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

    public String getBuyer() {
        return buyer;
    }

    public void setBuyer(String buyer) {
        this.buyer = buyer;
    }

    public String getSeller() {
        return seller;
    }

    public void setSeller(String seller) {
        this.seller = seller;
    }

    @Override
    public String toString() {
        return "Trade ID: " + tradeId + "\nSymbol: " + symbol + "\nQuantity: " + quantity +
               "\nPrice: ₹" + price + "\nBuyer: " + buyer + "\nSeller: " + seller;
    }
}