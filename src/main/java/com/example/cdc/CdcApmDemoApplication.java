package com.example.cdc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class CdcApmDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(CdcApmDemoApplication.class, args);
    }

}