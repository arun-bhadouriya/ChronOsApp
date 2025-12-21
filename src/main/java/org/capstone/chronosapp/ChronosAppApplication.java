package org.capstone.chronosapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ChronosAppApplication {
    public static void main(String[] args) {
        SpringApplication.run(ChronosAppApplication.class, args);
    }
}
