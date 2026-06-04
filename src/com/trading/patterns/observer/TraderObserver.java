package com.trading.patterns.observer;

public class TraderObserver implements Observer {

    private String traderName;

    public TraderObserver(String traderName) {
        this.traderName = traderName;
    }

    @Override
    public void update(String message) {
        System.out.println( "\n[NOTIFICATION] " + traderName + " -> " + message);
    }

    public String getTraderName() {
        return traderName;
    }

    public void setTraderName(String traderName) {
        this.traderName = traderName;
    }
}