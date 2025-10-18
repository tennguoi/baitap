package com.example.baitap.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.baitap.entity.HocSinh;
import com.example.baitap.repository.HocSinhRepository; 
@Service
public class HocSinhService {
    @Autowired
    private HocSinhRepository hocSinhRepository;

    public List<HocSinh> getAllHocSinh() {
        if (hocSinhRepository == null) {
            throw new IllegalStateException("danh sách rỗng");
        }
        return hocSinhRepository.findAll();
    }
    public HocSinh getHocSinhById(Long id) {
        return hocSinhRepository.findById(id).orElse(null);
    }
    public HocSinh createHocSinh(HocSinh hocSinh) {
        return hocSinhRepository.save(hocSinh);
    }
    public HocSinh updateHocSinh(Long id, HocSinh hocSinhDetails) {
        HocSinh hocSinh = hocSinhRepository.findById(id).orElse(null);
        if (hocSinh != null) {
            hocSinh.setHoTen(hocSinhDetails.getHoTen());
            hocSinh.setTuoi(hocSinhDetails.getTuoi());
            hocSinh.setLop(hocSinhDetails.getLop());
            return hocSinhRepository.save(hocSinh);
        }
        return null;
    }
    public void deleteHocSinh(Long id) {
        hocSinhRepository.deleteById(id);
    }

}
