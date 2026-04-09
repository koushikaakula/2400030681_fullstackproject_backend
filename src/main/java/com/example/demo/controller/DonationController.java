package com.example.demo.controller;

import com.example.demo.model.Donation;
import com.example.demo.repository.DonationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173") // 🔥 important for frontend
@RequestMapping("/api/donations")
public class DonationController {

    @Autowired
    private DonationRepository repo;

    @PostMapping
    public Donation addDonation(@RequestBody Donation d) {
        return repo.save(d);
    }

    @GetMapping
    public List<Donation> getAll() {
        return repo.findAll();
    }
}