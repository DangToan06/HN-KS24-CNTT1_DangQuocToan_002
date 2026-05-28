package com.example.aopdemo.hackathon.dto;

import com.example.aopdemo.hackathon.enums.GamingGearType;
import lombok.Data;

@Data
public class GamingGearReposiveDto {
    private Long id;

    private String productName;

    private String serialCode;

    private Double price;

    private GamingGearType type;
}
