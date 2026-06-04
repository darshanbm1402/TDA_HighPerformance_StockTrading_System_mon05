package com.trading.eventstore;

import java.util.ArrayList;
import java.util.List;

public class EventStore {

    private static List<TradingEvent> events = new ArrayList<>();
    public static void saveEvent( TradingEvent event) {
        events.add(event);
        System.out.println( "\n[EVENT SAVED] " + event.getEventType());
    }

    public static List<TradingEvent> getEvents() {
        return events;
    }

    public static void displayEvents() {
        System.out.println( "\n========== EVENT STORE ==========" );
        if(events.isEmpty()) {
            System.out.println( "No events available." );
        }
        for(TradingEvent event : events) {
            System.out.println(event);
        }
        System.out.println( "=================================" );
    }
}