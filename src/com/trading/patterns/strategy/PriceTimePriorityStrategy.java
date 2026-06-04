package com.trading.patterns.strategy;

import com.trading.model.Order;

public class PriceTimePriorityStrategy implements MatchingStrategy {

    @Override
    public boolean match(Order buyOrder, Order sellOrder) {
        if (buyOrder == null || sellOrder == null) {
            return false;
        }
        if (buyOrder.getPrice() >= sellOrder.getPrice()) {
            return true;
        }
        return false;
    }
}