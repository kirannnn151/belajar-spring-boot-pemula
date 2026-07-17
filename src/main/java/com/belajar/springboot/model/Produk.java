package com.belajar.springboot.model;

public class Produk {
    private Long id;
    private String nama;
    private double harga;

    // Constructor
    public Produk(Long id, String nama, double harga) {
        this.id = id;
        this.nama = nama;
        this.harga = harga;
    }

    // Getter dan Setter (Wajib agar Spring bisa mengubahnya menjadi JSON)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public double getHarga() { return harga; }
    public void setHarga(double harga) { this.harga = harga; }
}