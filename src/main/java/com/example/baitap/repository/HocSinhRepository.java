package com.example.baitap.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.baitap.entity.HocSinh;

@Repository
public interface HocSinhRepository extends JpaRepository<HocSinh, Long> {}
    

