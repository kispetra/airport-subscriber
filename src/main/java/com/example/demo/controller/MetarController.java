package com.example.demo.controller;

import com.example.demo.model.Metar;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.demo.service.MetarService;

@RestController
@RequestMapping("/airport/{icaoCode}/METAR")
public class MetarController {
    private MetarService metarService;

    public MetarController(MetarService metarService){
        this.metarService=metarService;
    }
    @PostMapping
    public ResponseEntity<Metar> saveMetar(@PathVariable String icaoCode, @RequestBody Metar request){
        Metar saved = metarService.saveMetar(icaoCode, request.getData());
        return ResponseEntity.ok(saved);
    }

    @GetMapping
    public ResponseEntity<Metar> getLatestMetar(@PathVariable String icaoCode){
        return metarService.getLatestMetar(icaoCode).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
}
