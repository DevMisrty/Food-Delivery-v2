package com.spring.multivendorfooddeliveryappv2.model;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;


public enum ROLE {

    CUSTOMER,
    RESTAURANT_OWNER,
    ADMIN
}