package com.example.baitap.entity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "HocSinh")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class HocSinh {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "hoten", nullable = false)
    private String hoTen;
    
    @Column(name = "tuoi")
    private Integer tuoi;
    
    @Column(name = "lop")
    private String lop;
}