package com.office_entry.controller;

import java.awt.PageAttributes.MediaType;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.office_entry.entity.Visitor;
import com.office_entry.repository.VisitorRepository;

@RestController
@RequestMapping("/api/visitor")
public class VisitorController {
	private final VisitorRepository visitorRepo;

    public VisitorController(VisitorRepository visitorRepo) {
        this.visitorRepo = visitorRepo;
    }

    // 1️⃣ Register Visitor
    @PostMapping("/register")
    public ResponseEntity<Visitor> registerVisitor(
            @RequestParam String name,
            @RequestParam String phoneNumber,
            @RequestParam String purpose,
            @RequestParam String address,
            @RequestParam String photoPath
    ) {
        Visitor v = new Visitor();
        v.setName(name);
        v.setPhoneNumber(phoneNumber);
        v.setPurpose(purpose);
        v.setAddress(address);
        v.setPhotoPath(photoPath);
        v.setCheckInTime(LocalDateTime.now());
        Visitor saved = visitorRepo.save(v);
        return ResponseEntity.ok(saved);
    }

    // 2️⃣ Visitor Check-Out
    @PostMapping("/checkout")
    public ResponseEntity<Visitor> checkOutVisitor(@RequestParam Long id) {
        Visitor v = visitorRepo.findById(id).orElse(null);
        if (v == null) return ResponseEntity.notFound().build();
        v.setCheckOutTime(LocalDateTime.now());
        Visitor saved = visitorRepo.save(v);
        return ResponseEntity.ok(saved);
    }
}
