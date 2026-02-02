package com.example.productmanagementsystem.Model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
@Data // lombok
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "Product")
public class ProductModel {
    @Id
    private String id;
    @NotBlank(message = "pls enter Your name")
    private String name;
    @Max(Integer.MAX_VALUE)
    @Min(1)
    private int price;
    private int rating;






}