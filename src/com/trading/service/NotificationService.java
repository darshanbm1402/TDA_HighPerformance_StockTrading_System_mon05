package com.trading.service;

import com.trading.patterns.observer.TraderObserver;
import com.trading.patterns.singleton.MarketManager;

public class NotificationService {
    private MarketManager marketManager;

    public NotificationService() {
        marketManager = MarketManager.getInstance();
    }

    public void subscribe(String traderName) {
        marketManager.addObserver( new TraderObserver( traderName));
    }
}