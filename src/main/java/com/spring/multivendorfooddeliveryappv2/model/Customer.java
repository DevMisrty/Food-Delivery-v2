package com.spring.multivendorfooddeliveryappv2.model;


import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor @AllArgsConstructor
@Builder
@Entity
public class Customer {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String phoneNumber;

    @Column(nullable = false)
    private String address;

    @OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval = true)
    private Users users;

    @Override
    public String toString() {
        return "Customer{" +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", address='" + address + '\'' +
                ", firstName='" + (users != null ? users.getFirstName() : null) + '\'' +
                ", lastName='" + (users != null ? users.getLastName() : null) + '\'' +
                ", email='" + (users != null ? users.getEmail() : null) + '\'' +
                ", role=" + (users != null ? users.getRole() : null) +
                "}";
    }
}
