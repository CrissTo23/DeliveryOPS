package com.deliveryops.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StoreResponse {
    private Long id;
    private String name;
    private String address;
    private String city;
}
