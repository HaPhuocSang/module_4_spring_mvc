package com.example.customermanagement.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class CustomerDto {
    private Long id;
    @NotBlank(message = "{customer.fullName.notBlank}")
    private String fullName;
    @NotBlank(message = "{customer.email.notBlank}")
    @Email(message = "{customer.email.invalid}")
    private String email;
    @NotBlank(message = "{customer.phoneNumber.notBlank}")
    @Pattern(regexp = "^0[0-9]{9}$", message = "{customer.phoneNumber.invalid}")
    private String phoneNumber;
    @NotBlank(message = "{customer.address.notBlank}")
    private String address;
    @NotNull(message = "{customer.dateOfBirth.notNull}")
    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime dateOfBirth;
}
