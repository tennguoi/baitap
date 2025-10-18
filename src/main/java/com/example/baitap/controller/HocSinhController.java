package com.example.baitap.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.baitap.entity.HocSinh;
import com.example.baitap.service.HocSinhService;


@RestController
@RequestMapping("/api/hocsinh")
public class HocSinhController {
    @Autowired
    private HocSinhService hocSinhService;
    @GetMapping
    public ResponseEntity<List<HocSinh>> getAllHocSinh() {
        List<HocSinh> danhSach = hocSinhService.getAllHocSinh();
        return ResponseEntity.ok(danhSach);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<HocSinh> getHocSinhById(@PathVariable Long id) {
        HocSinh hocSinh = hocSinhService.getHocSinhById(id);
        if (hocSinh != null) {
            return ResponseEntity.ok(hocSinh);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    @PostMapping
    public ResponseEntity<HocSinh> createHocSinh(@RequestBody HocSinh hocSinh) {
        HocSinh createdHocSinh = hocSinhService.createHocSinh(hocSinh);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdHocSinh);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<HocSinh> updateHocSinh(@PathVariable Long id, @RequestBody HocSinh hocSinh) {
        try {
            HocSinh updatedHocSinh = hocSinhService.updateHocSinh(id, hocSinh);
            return ResponseEntity.ok(updatedHocSinh);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHocSinh(@PathVariable Long id) {
        try {
            hocSinhService.deleteHocSinh(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    @PatchMapping("/{id}")
    public ResponseEntity<HocSinh> patchHocSinh(@PathVariable Long id, @RequestBody HocSinh hocSinh) {
        try {
            HocSinh updatedHocSinh = hocSinhService.updateHocSinh(id, hocSinh);
            return ResponseEntity.ok(updatedHocSinh);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
}
