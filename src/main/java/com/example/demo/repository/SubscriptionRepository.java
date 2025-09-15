package com.example.demo.repository;

import com.example.demo.model.Subscription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SubscriptionRepository extends JpaRepository<Subscription, String> {
    Optional<Subscription> findByIcaoCode(String icaoCode);
    void deleteByIcaoCode(String icaoCode);
    boolean existsByIcaoCode(String icaoCode);
}
