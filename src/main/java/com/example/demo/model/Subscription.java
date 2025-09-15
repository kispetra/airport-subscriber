package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "subscriptions")
public class Subscription {
    @Id
    @Column(name = "icao_code", nullable = false, unique = true)
    private String icaoCode;

    public Subscription() {}
    public Subscription (String icaoCode) {
        this.icaoCode = icaoCode;
    }
    public  String getIcaoCode(){
        return icaoCode;
    }
    public void setIcaoCode(String icaoCode) {
        this.icaoCode = icaoCode;
    }
}
