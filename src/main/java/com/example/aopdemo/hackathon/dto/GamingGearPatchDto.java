package com.example.aopdemo.hackathon.dto;

import com.example.aopdemo.hackathon.enums.GamingGearType;
import jakarta.validation.constraints.Min;
import lombok.Data;

@Data
public class GamingGearPatchDto {

    private String productName;

    private String serialCode;

    @Min(value = 0, message = "Giá sản phẩm phải lớn hơn 0")
    private Double price;

    private GamingGearType type;
}
