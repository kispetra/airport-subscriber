package com.example.demo.repository;

import com.example.demo.model.Metar;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MetarRepository extends JpaRepository<Metar, Long> {
    Optional<Metar> findTopByIcaoCodeOrderByCreatedAtDesc(String icaoCode);

}
