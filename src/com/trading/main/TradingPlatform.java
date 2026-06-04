package com.trading.main;

import java.util.Scanner;
import com.trading.engine.PriceEngine;
import com.trading.eventstore.EventReplay;
import com.trading.eventstore.EventStore;
import com.trading.model.Trader;
import com.trading.service.AnalyticsService;
import com.trading.service.MarketDataService;
import com.trading.service.NotificationService;
import com.trading.service.TradingService;
import com.trading.util.PerformanceMonitor;

public class TradingPlatform {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        TradingService tradingService = new TradingService();
        MarketDataService marketService = new MarketDataService();
        NotificationService notificationService = new NotificationService();
        PriceEngine priceEngine = new PriceEngine();

        priceEngine.simulateMarket();
        Trader currentTrader = null;

        while (true) {
            System.out.println( "\n==================================================" );
            System.out.println( " 		HIGH PERFORMANCE STOCK TRADING PLATFORM" );
            System.out.println( "====================================================" );

            System.out.println("1.  Register Trader");
            System.out.println("2.  Login");
            System.out.println("3.  View Market Data");
            System.out.println("4.  Subscribe Notifications");
            System.out.println("5.  Buy Stock");
            System.out.println("6.  Sell Stock");
            System.out.println("7.  View Trades");
            System.out.println("8.  View Analytics");
            System.out.println("9.  View Event Store");
            System.out.println("10. Replay Events");
            System.out.println("11. Performance Metrics");
            System.out.println("12. Exit");
            System.out.print("\nEnter Choice : ");
            
            int choice = scanner.nextInt();
            switch (choice) {

            case 1:
                System.out.print("Name : ");
                String name = scanner.next();
                System.out.print("Username : ");
                String username = scanner.next();
                System.out.print("Password : ");
                String password = scanner.next();
                System.out.print("Initial Balance : ");
                double balance = scanner.nextDouble();
                Trader trader = tradingService.registerTrader(
                                	name,
                                	username,
                                	password,
                                	balance);
                System.out.println( "\nTrader Registered Successfully" );
                System.out.println(trader);
                break;

            case 2:
                System.out.print( "Username : " );
                String loginUser = scanner.next();
                System.out.print( "Password : " );
                String loginPass = scanner.next();

                currentTrader = tradingService.login(
                                	loginUser,
                                	loginPass);
                if(currentTrader != null) {
                    System.out.println( "\nLogin Successful" );
                    System.out.println( "Welcome "  + currentTrader.getTraderName());
                } 
                else {
                    System.out.println( "\nInvalid Credentials" );
                }
                break;

            case 3:
                marketService.displayMarketData();
                break;

            case 4:
                if(currentTrader == null) {
                    System.out.println( "Please Login First" );
                } 
                else {
                    notificationService.subscribe(currentTrader.getTraderName());
                    System.out.println( "Subscribed Successfully" );
                }
                break;

            case 5:
                if(currentTrader == null) {
                    System.out.println( "Please Login First" );
                    break;
                }
                System.out.print( "Stock Symbol : " );
                String buySymbol = scanner.next();
                System.out.print( "Quantity : " );
                int buyQty = scanner.nextInt();
                System.out.print( "Price : ");
                double buyPrice = scanner.nextDouble();
                tradingService.placeOrder( "BUY",
                        			buySymbol,
                        			currentTrader.getTraderId(),
                        			buyQty,
                        			buyPrice);
                break;

            case 6:
                if(currentTrader == null) {
                    System.out.println( "Please Login First" );
                    break;
                }
                System.out.print( "Stock Symbol : ");
                String sellSymbol = scanner.next();
                System.out.print( "Quantity : ");
                int sellQty = scanner.nextInt();
                System.out.print( "Price : " );
                double sellPrice = scanner.nextDouble();
                tradingService.placeOrder( "SELL",
                        			sellSymbol,
                        			currentTrader.getTraderId(),
                        			sellQty,
                        			sellPrice);
                break;

            case 7:
                tradingService.getMatchingEngine().displayTrades();
                break;

            case 8:
                AnalyticsService analytics = new AnalyticsService(tradingService.getMatchingEngine());
                analytics.displayAnalytics();
                break;

            case 9:
                EventStore.displayEvents();
                break;

            case 10:
                EventReplay replay = new EventReplay();
                replay.replayEvents();
                break;

            case 11:

                PerformanceMonitor
                        .displayMetrics();

                break;

            case 12:
                System.out.println( "\nThank You" );
                scanner.close();
                System.exit(0);
                break;

            default:
                System.out.println( "\nInvalid Choice" );
            }
        }
    }
}