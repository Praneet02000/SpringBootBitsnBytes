package com.bitsnbytes.productlist.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name="product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //for auto generation of id
    private Long id;
    private String name;
    private String description;
    private Double price;

    //in many we will have join column which will be the id of other table
    @ManyToOne
    @JoinColumn(name="category_id",nullable = false)
    private Category category;

}
