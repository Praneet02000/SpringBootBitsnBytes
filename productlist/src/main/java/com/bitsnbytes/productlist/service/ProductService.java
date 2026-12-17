package com.bitsnbytes.productlist.service;

import com.bitsnbytes.productlist.repository.ProductRepository;
import org.springframework.stereotype.Service;

//best way is to create an interface and create implementation class for it
@Service
public class ProductService {

    private ProductRepository productRepository;
}
