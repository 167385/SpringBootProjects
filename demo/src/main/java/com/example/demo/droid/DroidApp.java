package com.example.demo.droid;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DroidApp {
public static void main(String[] args)
{
    SpringApplication.run(DroidApp.class, args);
}
}

@Data
@NoArgsConstructor
@AllArgsConstructor
class Packages {
    private int id;
    private String name;
    private int num;
    private String code;
}