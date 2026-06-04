package com.trading.model;

public class Trader {
    private int traderId;
    private String traderName;
    private String username;
    private String password;
    private double balance;

    public Trader() { }

    public Trader( int traderId, String traderName, String username,
                   String password, double balance) {
        this.traderId = traderId;
        this.traderName = traderName;
        this.username = username;
        this.password = password;
        this.balance = balance;
    }

    public int getTraderId() {
        return traderId;
    }

    public void setTraderId(int traderId) {
        this.traderId = traderId;
    }

    public String getTraderName() {
        return traderName;
    }

    public void setTraderName(String traderName) {
        this.traderName = traderName;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "Trader ID: " + traderId + "\nName: " + traderName +
               "\nUsername: " + username + "\nBalance: ₹" + balance;
    }
}