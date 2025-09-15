package com.example.demo.exception;

public class SubscriptionNotFoundException extends RuntimeException{
    public SubscriptionNotFoundException(String icaoCode){
        super("Subscription for airport" + icaoCode + "not found.");
    }
}
