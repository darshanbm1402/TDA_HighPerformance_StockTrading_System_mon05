package com.trading.patterns.command;

import com.trading.model.Order;

public class SellCommand implements Command {
    private Order order;

    public SellCommand(Order order) {
        this.order = order;
    }

    @Override
    public void execute() {
        System.out.println( "\n[SELL ORDER EXECUTED]" );
        System.out.println(order);
    }
}