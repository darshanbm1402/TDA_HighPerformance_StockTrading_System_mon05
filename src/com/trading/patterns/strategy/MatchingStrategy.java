package com.trading.patterns.strategy;

import com.trading.model.Order;

public interface MatchingStrategy {
    boolean match(Order buyOrder, Order sellOrder);
}