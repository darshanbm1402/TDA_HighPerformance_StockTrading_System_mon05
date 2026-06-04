package com.trading.model;

public class SellOrder extends Order {

    public SellOrder() {
        super();
    }

    public SellOrder( int orderId, int traderId,
    				  int quantity, String symbol, 
                      double price) {
        super( orderId, traderId, symbol, quantity,
               price, "SELL", "OPEN");
    }
}