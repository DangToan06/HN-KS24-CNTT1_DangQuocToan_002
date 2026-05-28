package com.example.aopdemo.hackathon.repository;

import com.example.aopdemo.hackathon.entity.GamingGear;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface GameGearRepository extends JpaRepository<GamingGear, Long> {

    Optional<GamingGear> findByIdAndIsDeleteFalse(Long gearId);

    Page<GamingGear> findByIsDeleteFalse(Pageable pageable);


    @Query("SELECT g FROM GamingGear g WHERE g.isDelete = false AND (LOWER(g.productName) LIKE LOWER(CONCAT('%', :keywork, '%')) OR LOWER(g.serialCode) LIKE LOWER(CONCAT('%', :keywork, '%')) )")
    Page<GamingGear> searchByKeyword(@Param("keywork") String keywork, Pageable pageable);

}
