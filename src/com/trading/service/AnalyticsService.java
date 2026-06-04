package com.trading.service;

import com.trading.engine.OrderMatchingEngine;

public class AnalyticsService {

    private OrderMatchingEngine engine;

    public AnalyticsService( OrderMatchingEngine engine) {
        this.engine = engine;
    }

    public void displayAnalytics() {
    	System.out.println( "\n====== ANALYTICS ======" );
        System.out.println( "Total Trades : " + engine.getTotalTrades());
        System.out.println( "=======================" );
    }
}