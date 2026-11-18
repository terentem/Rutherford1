package com.fuib.rutherford;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RutherfordApplication {

    public static void main(String[] args) {
        System.out.println(
                java.util.TimeZone.getDefault().getID()
        );
        SpringApplication.run(RutherfordApplication.class, args);
    }

}
