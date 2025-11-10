package com.example.demo.maindemo;

import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.List;

@Repository
public class UserRepository {

    List<Product> getAllUser()
    {
        return Arrays.asList(new Product(1, "mad", 100),
                new Product(12, "angry", 101),
                new Product(113, "don't know", 112));
    }
}
