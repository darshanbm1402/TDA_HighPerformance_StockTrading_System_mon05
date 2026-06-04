package com.trading.service;

import java.util.ArrayList;
import java.util.List;
import com.trading.model.Portfolio;

public class PortfolioService {
    private List<Portfolio> portfolios;

    public PortfolioService() {
        portfolios = new ArrayList<>();
    }

    public void addHolding(Portfolio portfolio) {
        portfolios.add(portfolio);
    }

    public void displayPortfolio( int traderId) {
        System.out.println( "\n====== PORTFOLIO ======" );
        boolean found = false;
        for(Portfolio portfolio : portfolios) {
            if(portfolio.getTraderId() == traderId) {
                System.out.println( portfolio );
                System.out.println( "------------------");
                found = true;
            }
        }

        if(!found) {
            System.out.println( "No Holdings Found.");
        }
    }
}