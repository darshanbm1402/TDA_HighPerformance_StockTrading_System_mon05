package com.trading.patterns.factory;

import com.trading.model.BuyOrder;
import com.trading.model.Order;
import com.trading.model.SellOrder;

public class OrderFactory {
	
    public static Order createOrder( String orderType,
    								 String symbol,
    								 int orderId,
    								 int traderId,
    						    	 int quantity,
    						    	 double price) {
    	if (orderType.equalsIgnoreCase("BUY")) {
            return new BuyOrder( orderId,
            					 traderId,
            					 quantity,
            					 symbol,
            					 price);
        }

        if (orderType.equalsIgnoreCase("SELL")) {
            return new SellOrder( orderId,
            					  traderId,
            					  quantity,
            					  symbol,
            					  price);
        }
        return null;
    }
}