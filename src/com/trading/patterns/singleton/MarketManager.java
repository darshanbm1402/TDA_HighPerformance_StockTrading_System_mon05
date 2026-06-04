package com.trading.patterns.singleton;

import java.util.ArrayList;
import java.util.List;
import com.trading.model.Stock;
import com.trading.patterns.observer.Observer;
import com.trading.patterns.observer.Subject;

public class MarketManager implements Subject {
    private static MarketManager instance;
    private List<Stock> stockList;
    private List<Observer> observers;

    private MarketManager() {
        stockList = new ArrayList<>();
        observers = new ArrayList<>();
        loadDefaultStocks();
    }

    public static synchronized MarketManager getInstance() {
        if (instance == null) {
            instance = new MarketManager();
        }
        return instance;
    }

    private void loadDefaultStocks() {
        stockList.add(new Stock("TCS", "Tata Consultancy Services", 3800));
        stockList.add(new Stock("INFY", "Infosys", 1600));
        stockList.add(new Stock("WIPRO", "Wipro Ltd", 550));
        stockList.add(new Stock("RELIANCE", "Reliance Industries", 2900));
        stockList.add(new Stock("HDFC", "HDFC Bank", 1700));
        stockList.add(new Stock("ICICI", "ICICI Bank", 1200));
        stockList.add(new Stock("SBIN", "State Bank of India", 850));
        stockList.add(new Stock("LT", "Larsen & Toubro", 3500));
    }

    public List<Stock> getAllStocks() {
        return stockList;
    }

    public Stock getStockBySymbol(String symbol) {
        for (Stock stock : stockList) {
            if (stock.getSymbol().equalsIgnoreCase(symbol)) {
                return stock;
            }
        }
        return null;
    }

    public void updatePrice(String symbol, double newPrice) {
        Stock stock = getStockBySymbol(symbol);
        if (stock != null) {
            stock.setCurrentPrice(newPrice);
            notifyObservers( "Price Update -> " + symbol + " : ₹" + newPrice);
        }
    }

    public void displayMarketData() {
        System.out.println(" \n========== LIVE MARKET DATA ==========" );
        for (Stock stock : stockList) {
            System.out.println(stock);
        }
        System.out.println( "======================================" );
    }

    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String message) {
        for (Observer observer : observers) {
            observer.update(message);
        }
    }
}