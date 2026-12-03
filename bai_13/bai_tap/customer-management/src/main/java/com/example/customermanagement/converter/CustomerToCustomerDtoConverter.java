package com.example.customermanagement.converter;

import com.example.customermanagement.dto.CustomerDto;
import com.example.customermanagement.entity.Customer;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class CustomerToCustomerDtoConverter implements Converter<Customer, CustomerDto> {
    @Override
    public CustomerDto convert(Customer customer) {
        return new CustomerDto(customer.getId(), customer.getFullName(), customer.getEmail(), customer.getPhoneNumber(), customer.getAddress(), customer.getDateOfBirth());
    }
}
