package com.belajar.springboot.service;

import com.belajar.springboot.model.Produk;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service // Memberitahu Spring kalau kelas ini adalah Service (Bean)
public class ProdukService {

    private List<Produk> daftarProduk = new ArrayList<>();

    public ProdukService() {
        // Data tiruan awal
        daftarProduk.add(new Produk(1L, "Laptop Gaming", 15000000));
        daftarProduk.add(new Produk(2L, "Mouse Wireless", 300000));
    }

    // Method untuk mengambil semua produk
    public List<Produk> dapatkanSemuaProduk() {
        return daftarProduk;
    }
}