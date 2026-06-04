package com.trading.service;

import com.trading.patterns.singleton.MarketManager;

public class MarketDataService {
    private MarketManager marketManager;
    
    public MarketDataService() {
        marketManager = MarketManager.getInstance();
    }

    public void displayMarketData() {
        marketManager.displayMarketData();
    }
}