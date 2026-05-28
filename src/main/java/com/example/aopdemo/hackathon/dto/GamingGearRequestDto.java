package com.example.aopdemo.hackathon.dto;

import com.example.aopdemo.hackathon.enums.GamingGearType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class GamingGearRequestDto {

    @NotBlank(message = "Tên sản phẩm không được để trống")
    private String productName;

    @NotBlank(message = "Mã sản phẩm không được để trống")
    private String serialCode;

    @Min(value = 0, message = "Giá sản phẩm phải lớn hơn 0")
    private Double price;

    @NotBlank(message = "Kiểu sản phảm không được để trống")
    private GamingGearType type;
}
