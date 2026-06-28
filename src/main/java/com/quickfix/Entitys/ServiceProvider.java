package com.quickfix.Entitys;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.quickfix.Enums.ProviderActiveStatus;
import com.quickfix.Enums.VerifiedStatus;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "service_providers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ServiceProvider {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long providerId;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(unique = true, nullable = false, length = 30)
    private String email;

    @Column(nullable = false, length = 15)
    private String password;

    @Column(unique = true, nullable = false, length = 15)
    private String phone;

    @Column(nullable = false, length = 255)
    private String address;

    @Column(nullable = false,length = 3)
    private Integer experience;

    @Column(nullable = false, length = 100)
    private String serviceName;

    @Column(nullable = false,length = 50)
    private Double amount;

    @Column(nullable = false, length = 255)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private VerifiedStatus verifiedStatus;

    @Enumerated(EnumType.STRING)
    @Column(name = "provider_active_status", nullable = false)
    private ProviderActiveStatus providerActiveStatus;

    @JsonIgnore
    @OneToMany(mappedBy = "provider", cascade = CascadeType.ALL)
    private List<Booking> bookings;

    @JsonIgnore
    @OneToMany(mappedBy = "provider", cascade = CascadeType.ALL)
    private List<Review> reviews;
}