package com.example.demo.service;

import com.example.demo.model.Metar;
import org.springframework.stereotype.Service;
import com.example.demo.repository.MetarRepository;
import com.example.demo.repository.SubscriptionRepository;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class MetarService {
    private final MetarRepository metarRepository;
    private final SubscriptionRepository subscriptionRepository;

    public MetarService (MetarRepository metarRepository, SubscriptionRepository subscriptionRepository){
        this.metarRepository=metarRepository;
        this.subscriptionRepository=subscriptionRepository;
    }
    public Metar saveMetar(String icaoCode, String data){
        subscriptionRepository.findByIcaoCode(icaoCode).orElseThrow(() -> new RuntimeException("Airport not subscribed:" + icaoCode));

        Metar metar = new Metar();
        metar.setIcaoCode(icaoCode);
        metar.setData(data);
        metar.setCreatedAt(LocalDateTime.now());
        return metarRepository.save(metar);
    }

    public Optional<Metar> getLatestMetar(String icaoCode){
        return metarRepository.findTopByIcaoCodeOrderByCreatedAtDesc(icaoCode);
    }
}
