package com.example.phonemanagement.controller;

import com.example.phonemanagement.entity.Smartphone;
import com.example.phonemanagement.service.SmartphoneService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/smartphones")
public class SmartphoneController {
    @Autowired
    private SmartphoneService smartphoneService;

    @PostMapping
    public ResponseEntity<Smartphone> createSmartphone(@RequestBody Smartphone smartphone) {
        return new ResponseEntity<>(smartphoneService.save(smartphone), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<Iterable<Smartphone>> listSmartphones() {
        return new ResponseEntity<>(smartphoneService.findAll(), HttpStatus.OK);
    }

    @GetMapping("/update/{id}")
    public ResponseEntity<Smartphone> updateSmartphone(@PathVariable("id") Long id) {
        Optional<Smartphone> smartphone = smartphoneService.findById(id);
        return smartphone.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Smartphone>  updateSmartphone(@PathVariable("id") Long id, @RequestBody Smartphone smartPhone) {
        smartPhone.setId(id);
        if(smartphoneService.update(smartPhone)){
            return ResponseEntity.ok(smartPhone);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSmartphone(@PathVariable("id") Long id) {
        Optional<Smartphone> smartphoneOptional = smartphoneService.findById(id);
        if (smartphoneOptional.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        smartphoneService.remove(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}