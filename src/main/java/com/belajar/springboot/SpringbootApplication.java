package com.belajar.springboot; // 1. Pastikan package-nya sesuai dengan folder tempatnya berada sekarang

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication // 2. Anotasi sakti Spring Boot
public class SpringbootApplication {

    public static void main(String[] args) {
        // 3. Perintah untuk menyalakan server Tomcat internal dan menjalankan aplikasi
        SpringApplication.run(SpringbootApplication.class, args); 
    }

}