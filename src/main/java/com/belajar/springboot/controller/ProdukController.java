package com.belajar.springboot.controller;

import com.belajar.springboot.model.Produk;
import com.belajar.springboot.service.ProdukService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController // Menandakan ini adalah controller REST API
@RequestMapping("/api/produk") // URL dasar untuk controller ini
public class ProdukController {

    @Autowired // Dependency Injection: Spring otomatis memasukkan objek ProdukService ke sini
    private ProdukService produkService;

    // Menangani HTTP GET Request ke URL: http://localhost:8080/api/produk
    @GetMapping
    public List<Produk> getAll() {
        return produkService.dapatkanSemuaProduk();
    }
}