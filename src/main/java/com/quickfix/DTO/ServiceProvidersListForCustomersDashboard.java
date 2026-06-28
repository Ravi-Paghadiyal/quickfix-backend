package com.quickfix.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ServiceProvidersListForCustomersDashboard {
    private Long providerId;
    private String name;
    private String address;
    private Integer experience;
    private String serviceName;
    private Double amount;
    private String description;
    private int rating;
}
