package com.example.customermanagement.service;

import com.example.customermanagement.converter.CustomerDtoToCustomerConverter;
import com.example.customermanagement.converter.CustomerToCustomerDtoConverter;
import com.example.customermanagement.dto.CustomerDto;
import com.example.customermanagement.entity.Customer;
import com.example.customermanagement.repository.ICustomerRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Optional;

@Service
public class CustomerService implements ICustomerService {
    private final ICustomerRepository customerRepository;
    private final CustomerDtoToCustomerConverter customerDtoToCustomerConverter;
    private final CustomerToCustomerDtoConverter customerToCustomerDtoConverter;

    public CustomerService(ICustomerRepository customerRepository, CustomerDtoToCustomerConverter customerDtoToCustomerConverter, CustomerToCustomerDtoConverter customerToCustomerDtoConverter) {
        this.customerRepository = customerRepository;
        this.customerDtoToCustomerConverter = customerDtoToCustomerConverter;
        this.customerToCustomerDtoConverter = customerToCustomerDtoConverter;
    }

    @Override
    public Page<CustomerDto> findAll(Integer page, Integer size) {
        Sort sort = Sort.by("createdAt").descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Customer> customers = customerRepository.findAll(pageable);
        return customers.map(customerToCustomerDtoConverter::convert);
    }

    @Override
    public Page<CustomerDto> findByName(String name, Integer page, Integer size) {
        Sort sort = Sort.by("createdAt").ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Customer> customers = customerRepository.findByFullNameContainingIgnoreCase(name, pageable);
        return customers.map(customerToCustomerDtoConverter::convert);
    }

    @Override
    public Optional<CustomerDto> findById(Long id) {
        return customerRepository.findById(id).map(customerToCustomerDtoConverter::convert);
    }

    @Override
    public boolean save(CustomerDto customerDto) {
        if (customerDto.getId() != null) {
            return false;
        }
        customerRepository.save(Objects.requireNonNull(customerDtoToCustomerConverter.convert(customerDto)));
        return true;
    }

    @Override
    public boolean update(CustomerDto customerDto) {
        if (customerRepository.existsById(customerDto.getId())) {
            customerRepository.save(Objects.requireNonNull(customerDtoToCustomerConverter.convert(customerDto)));
            return true;
        }
        return false;
    }

    @Override
    public boolean deleteById(Long id) {
        if (customerRepository.existsById(id)) {
            customerRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
