package com.example.productmanagementsystem.Controller;

import com.example.productmanagementsystem.Model.ProductModel;
import com.example.productmanagementsystem.Service.ProductService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping("/add_product")
    public ProductModel addproduct( @Valid @RequestBody ProductModel product){
        return service.addProduct(product);

    }

    // Display product

    @GetMapping("/products")
    public List<ProductModel> getproducts(){
        return service.getProduct();
    }

    @PutMapping("/update/{id}")
    public ProductModel updateproduct(@PathVariable String id,@RequestBody ProductModel product){
        return service.update(id,product);
    }

    @DeleteMapping("delete/{id}")
    public void delete(@PathVariable String id){
        service.delete(id);
    }





}