package com.klef.fsad.exam;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SupplierOrderApplication {

    public static void main(String[] args) {
        SpringApplication.run(SupplierOrderApplication.class, args);
        System.out.println("========================================");
        System.out.println("  Supplier Order Application Started!  ");
        System.out.println("  Database : fsadexam                  ");
        System.out.println("  Port     : 8080                      ");
        System.out.println("========================================");
    }
}
