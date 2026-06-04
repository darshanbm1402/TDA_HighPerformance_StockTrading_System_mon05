package com.trading.patterns.command;

import com.trading.model.Order;

public class BuyCommand implements Command {
    private Order order;
    
    public BuyCommand(Order order) {
        this.order = order;
    }

    @Override
    public void execute() {
        System.out.println( "\n[BUY ORDER EXECUTED]" );
        System.out.println(order);
    }
}