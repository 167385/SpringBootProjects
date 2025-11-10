package com.example.demo.maindemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController{

    @Autowired
    productService servic;
    
    @RequestMapping("/products")
    public List<Product> product()
    {
        return servic.getProduct();
    }

    @RequestMapping("/products/{mypid}")
    public Product grtProductById(@PathVariable int mypid)
    {
        return servic.getProductByIds(mypid);
    }

    @RequestMapping("/store")
    public void addProduct(@RequestBody Product prod)
    {
        servic.addProduct(prod);
    }

    
}