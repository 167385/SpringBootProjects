package com.example.demo.maindemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class productService
{
    private final UserRepository userRepository;

    @Autowired
    productService(UserRepository userRepository)
    {
        this.userRepository=userRepository;
    }

public List<Product> getProduct()
{
    return userRepository.getAllUser();
}

public Product getProductByIds(int id)
{
    return userRepository.getAllUser().get(id);
}

public void addProduct(Product prod)
{
    userRepository.getAllUser().add(prod);
}
}