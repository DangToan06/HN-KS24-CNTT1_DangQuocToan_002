package com.example.aopdemo.hackathon.entity;

import com.example.aopdemo.hackathon.enums.GamingGearType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "GameGear")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class GamingGear {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String productName;

    @Column(nullable = false)
    private String serialCode;

    @Column(nullable = false)
    private Double price;

    @Column(nullable = false)
    private GamingGearType type;

    @Column(name = "is_delete")
    private Boolean isDelete;
}
