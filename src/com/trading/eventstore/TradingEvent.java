package com.trading.eventstore;

import java.time.LocalDateTime;

public class TradingEvent {

    private String eventType;
    private String description;
    private LocalDateTime timestamp;

    public TradingEvent() { }

    public TradingEvent(String eventType, String description) {
        this.eventType = eventType;
        this.description = description;
        this.timestamp = LocalDateTime.now();
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return timestamp +  " | " + eventType +  " | " + description;
    }
}