package com.trading.patterns.command;

import com.trading.model.Order;

public class CancelOrderCommand implements Command {
    private Order order;
    
    public CancelOrderCommand(Order order) {
        this.order = order;
    }

    @Override
    public void execute() {
        order.setStatus( "CANCELLED" );
        System.out.println( "\n[ORDER CANCELLED]" );
        System.out.println(order);
    }
}