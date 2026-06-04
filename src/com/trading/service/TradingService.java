package com.trading.service;

import java.util.ArrayList;
import java.util.List;
import com.trading.engine.OrderMatchingEngine;
import com.trading.eventstore.EventStore;
import com.trading.eventstore.TradingEvent;
import com.trading.model.Order;
import com.trading.model.Trader;
import com.trading.patterns.factory.OrderFactory;

public class TradingService {
    private List<Trader> traders;
    private OrderMatchingEngine matchingEngine;
    private int traderCounter = 1;
    private int orderCounter = 100;

    public TradingService() {
        traders = new ArrayList<>();
        matchingEngine = new OrderMatchingEngine();
    }

    public Trader registerTrader( String name, String username,
    							  String password, double balance) {
        Trader trader = new Trader( traderCounter++, name,
        							username, password, balance);
        traders.add(trader);
        EventStore.saveEvent( new TradingEvent( "TRADER_REGISTERED", name));
        return trader;
    }

    public Trader login( String username, String password) {
        for(Trader trader : traders) {
            if(trader.getUsername().equals(username) && trader.getPassword().equals(password)) {
                return trader;
            }
        }
        return null;
    }

    public void placeOrder( String type, String symbol,
    						int traderId, int quantity, double price) {
        Order order = OrderFactory.createOrder( type, symbol, traderId,
        										orderCounter++, quantity, price);
        matchingEngine.addOrder(order);
    }

    public OrderMatchingEngine getMatchingEngine() {
        return matchingEngine;
    }

    public List<Trader> getTraders() {
        return traders;
    }
}