package com.example.customermanagement.converter;

import com.example.customermanagement.dto.CustomerDto;
import com.example.customermanagement.entity.Customer;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class CustomerDtoToCustomerConverter implements Converter<CustomerDto, Customer> {
    @Override
    public Customer convert(CustomerDto customerDto) {
        return new Customer(customerDto.getId(), customerDto.getFullName(), customerDto.getEmail(), customerDto.getPhoneNumber(), customerDto.getAddress(), customerDto.getDateOfBirth(), null);
    }
}
