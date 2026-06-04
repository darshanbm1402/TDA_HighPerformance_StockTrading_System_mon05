package com.trading.eventstore;

public class EventReplay {
    public void replayEvents() {

        System.out.println( "\n====== REPLAYING EVENTS ======" );
        for(TradingEvent event : EventStore.getEvents()) {
            System.out.println(event);

            try {
                Thread.sleep(500);
            } 
            catch(Exception e) {
                e.printStackTrace();
            }
        }
        System.out.println( "==============================" );
    }
}