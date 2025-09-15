package com.example.demo.controller;

import com.example.demo.model.Subscription;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.demo.service.SubscriptionService;

import java.util.List;

@RestController
@RequestMapping("/subscriptions")
public class SubscriptionController {
    private final SubscriptionService subscriptionService;

    public SubscriptionController(SubscriptionService subscriptionService){
        this.subscriptionService = subscriptionService;
    }
    @PostMapping
    public ResponseEntity<Subscription> subscribe(@RequestBody Subscription request){
        return ResponseEntity.ok(subscriptionService.addSubscription(request.getIcaoCode()));
    }
    @GetMapping
    public ResponseEntity<List<Subscription>> getAll(){
        return ResponseEntity.ok(subscriptionService.getAllSubscriptions());
    }
    @DeleteMapping("/{icaoCode}")
    public ResponseEntity<Void> unsubscribe(@PathVariable String icaoCode){
        subscriptionService.deleteSubscription(icaoCode);
        return ResponseEntity.noContent().build();
    }
}
