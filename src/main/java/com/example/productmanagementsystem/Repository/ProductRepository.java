package com.example.productmanagementsystem.Repository;

import com.example.productmanagementsystem.Model.ProductModel;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductRepository extends MongoRepository <ProductModel, String> {
}