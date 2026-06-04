package com.trading.model;

public class BuyOrder extends Order {

    public BuyOrder() {
        super();
    }

    public BuyOrder( int orderId, int traderId, int quantity, 
    				 String symbol, double price) {
        super( orderId, traderId, symbol, quantity,
               price, "BUY", "OPEN");
    }
}