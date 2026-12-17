package com.bitsnbytes.productlist.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class Category {

    //ONE CATEGORY CAN HAVE MANY PRODUCTS SO ONE->MANY
    //many products can belong to same category so MANY->ONE

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    //there is category field in product
    //to reflect the changes in category to product also we will use casacade type
    @OneToMany(mappedBy = "category",cascade = CascadeType.ALL)
    private List<Product> products= new ArrayList<>();
}
