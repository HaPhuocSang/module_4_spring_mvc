package com.example.phonemanagement.service;

import com.example.phonemanagement.entity.Smartphone;

import java.util.Optional;

public interface ISmartphoneService {
    Iterable<Smartphone> findAll();

    Optional<Smartphone> findById(Long id);

    Smartphone save(Smartphone smartPhone);

    boolean update(Smartphone smartPhone);

    void remove(Long id);
}
