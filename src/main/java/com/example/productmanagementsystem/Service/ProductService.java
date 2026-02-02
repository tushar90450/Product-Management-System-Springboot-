package com.example.productmanagementsystem.Service;

import com.example.productmanagementsystem.Model.ProductModel;
import com.example.productmanagementsystem.Repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository ;
    public ProductService( ProductRepository repository){
        this.repository= repository;

    }

    public ProductModel addProduct(ProductModel Product){
        return repository.save(Product);
    }

    // Display

    public List<ProductModel> getProduct(){
        return repository.findAll();
    }

    //update

    public ProductModel update(String id, ProductModel Product){
        ProductModel existing =  repository.findById(id)
                .orElseThrow(() -> new RuntimeException("no Product found"));
        existing.setId(Product.getId());
        existing.setName(Product.getName());
        existing.setRating(Product.getRating());


        return repository.save(existing);


    }

    // delete
    public void delete(String id){
        ProductModel existing =  repository.findById(id)
                .orElseThrow(() -> new RuntimeException("no Product found"));
        repository.delete(existing);
    }

}