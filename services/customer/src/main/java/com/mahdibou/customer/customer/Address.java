package com.mahdibou.customer.customer;

import lombok.*;
import org.springframework.validation.annotation.Validated;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@Validated
public class Address {
    private  String street;
    private String houseName;
    private  String zipcode;
}
