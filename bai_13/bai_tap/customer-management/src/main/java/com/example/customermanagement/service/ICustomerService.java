package com.example.customermanagement.service;

import com.example.customermanagement.dto.CustomerDto;
import org.springframework.data.domain.Page;

import java.util.Optional;

public interface ICustomerService {
    Page<CustomerDto> findAll(Integer page, Integer size);

    Page<CustomerDto> findByName(String name, Integer page, Integer size);

    Optional<CustomerDto> findById(Long id);

    boolean save(CustomerDto customerDto);

    boolean update(CustomerDto customerDto);

    boolean deleteById(Long id);
}
