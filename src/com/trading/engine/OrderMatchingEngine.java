package com.trading.engine;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import com.trading.eventstore.EventStore;
import com.trading.eventstore.TradingEvent;
import com.trading.model.Order;
import com.trading.model.Trade;
import com.trading.patterns.strategy.MatchingStrategy;
import com.trading.patterns.strategy.PriceTimePriorityStrategy;

public class OrderMatchingEngine {
    private PriorityQueue<Order> buyOrders;
    private PriorityQueue<Order> sellOrders;
    private List<Trade> trades;
    private MatchingStrategy strategy;
    private int tradeCounter = 1;
    
    public OrderMatchingEngine() {
        buyOrders = new PriorityQueue<>( (o1, o2) -> Double.compare( o2.getPrice(), o1.getPrice()));
        sellOrders = new PriorityQueue<>( (o1, o2) -> Double.compare( o1.getPrice(), o2.getPrice()));
        trades = new ArrayList<>();
        strategy = new PriceTimePriorityStrategy();
    }

    public void addOrder(Order order) {
        if(order.getOrderType().equalsIgnoreCase("BUY")) {
            buyOrders.offer(order);
        } 
        else {
            sellOrders.offer(order);
        }
        EventStore.saveEvent( new TradingEvent( "ORDER_ADDED", order.getOrderType() + " Order ID " + order.getOrderId()));
        matchOrders();
    }

    private void matchOrders() {
        while(!buyOrders.isEmpty() && !sellOrders.isEmpty()) {
            Order buyOrder = buyOrders.peek();
            Order sellOrder = sellOrders.peek();
            if(strategy.match( buyOrder, sellOrder)) {
                buyOrders.poll();
                sellOrders.poll();
                buyOrder.setStatus( "EXECUTED" );
                sellOrder.setStatus( "EXECUTED" );
                Trade trade = new Trade( tradeCounter++, buyOrder.getSymbol(), Math.min( buyOrder.getQuantity(),  
                                				sellOrder.getQuantity()), sellOrder.getPrice(),
                                				"Trader-" + buyOrder.getTraderId(),
                                				"Trader-" + sellOrder.getTraderId());
                trades.add(trade);
                EventStore.saveEvent( new TradingEvent( "TRADE_EXECUTED", trade.toString()));
                System.out.println( "\nTRADE EXECUTED" );
                System.out.println(trade);
            } 
            else {
                break;
            }
        }
    }

    public List<Trade> getTrades() {
        return trades;
    }

    public void displayTrades() {
        System.out.println( "\n========== TRADES ==========" );
        if(trades.isEmpty()) {
        	System.out.println( "No trades executed." );
        }
        for(Trade trade : trades) {
            System.out.println(trade);
            System.out.println( "-----------------------" );
        }
    }

    public int getTotalTrades() {
        return trades.size();
    }
}