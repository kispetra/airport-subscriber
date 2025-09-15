package com.example.demo.service;

import com.example.demo.exception.SubscriptionNotFoundException;
import com.example.demo.model.Subscription;
import org.springframework.stereotype.Service;
import com.example.demo.repository.SubscriptionRepository;

import java.util.List;

@Service
public class SubscriptionService {
    private final SubscriptionRepository subscriptionRepository;

    public SubscriptionService (SubscriptionRepository subscriptionRepository){
        this.subscriptionRepository=subscriptionRepository;
    }
    public Subscription addSubscription (String icaoCode){
        if(subscriptionRepository.existsByIcaoCode(icaoCode)){
            throw new RuntimeException("Airport" + icaoCode + "is already subscribed.");
        }
        Subscription subscription = new Subscription();
        subscription.setIcaoCode(icaoCode);
        return subscriptionRepository.save(subscription);
    }
    public List<Subscription> getAllSubscriptions(){
        return subscriptionRepository.findAll();
    }
    public void deleteSubscription(String icaoCode){
        if(!subscriptionRepository.existsByIcaoCode(icaoCode)){
            throw new SubscriptionNotFoundException(icaoCode);
        }
        subscriptionRepository.deleteById(icaoCode);
    }
}
