package com.trading.engine;

import java.util.Random;
import com.trading.model.Stock;
import com.trading.patterns.singleton.MarketManager;

public class PriceEngine {
    private MarketManager marketManager;
    private Random random;

    public PriceEngine() {
        marketManager = MarketManager.getInstance();
        random = new Random();
    }

    public void updatePrices() {
        for(Stock stock : marketManager.getAllStocks()) {
            double currentPrice = stock.getCurrentPrice();
            double change = (random.nextDouble() * 20) - 10;
            double newPrice = currentPrice + change;
            if(newPrice < 1) {
                newPrice = 1;
            }
            marketManager.updatePrice( stock.getSymbol(), Math.round(newPrice * 100.0) / 100.0);
        }
    }

    public void simulateMarket() {
        Thread marketThread = new Thread(() -> {
            while(true) {
                try {
                    updatePrices();
                    Thread.sleep(5000);
                } 
                catch(Exception e) {
                    e.printStackTrace();
                }
            }
        });
        marketThread.setDaemon(true);
        marketThread.start();
    }
}