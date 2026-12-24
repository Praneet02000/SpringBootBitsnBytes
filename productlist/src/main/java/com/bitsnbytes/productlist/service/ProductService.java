package com.bitsnbytes.productlist.service;

import com.bitsnbytes.productlist.dto.ProductDTO;
import com.bitsnbytes.productlist.entity.Category;
import com.bitsnbytes.productlist.entity.Product;
import com.bitsnbytes.productlist.exception.CategoryNotFoundException;
import com.bitsnbytes.productlist.mapper.ProductMapper;
import com.bitsnbytes.productlist.repository.CategoryRepository;
import com.bitsnbytes.productlist.repository.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

//best way is to create an interface and create implementation class for it
@Service
@AllArgsConstructor
public class ProductService {

    private ProductRepository productRepository;
    private CategoryRepository categoryRepository;

    public ProductDTO createProduct(ProductDTO productDTO){
        //b4 adding product we have to check if the category is available or not
        //so we need category repository also

        //find by id will return optional
        Category category=categoryRepository.findById(productDTO.getCategoryId())
                .orElseThrow(()->new CategoryNotFoundException("Category id "+productDTO.getCategoryId()+" not found!"));

        //convert dto to entity
        Product product=ProductMapper.toProductEntity(productDTO,category);
        product=productRepository.save(product);

        //entity to dto
        return ProductMapper.toProductDTO(product);
    }

    //get all products
    public List<ProductDTO> getAllProducts(){
        return productRepository.findAll().stream().map(ProductMapper::toProductDTO).toList();
    }

    //get product by id
    public ProductDTO getProductById(Long id){
        Product product=productRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Product not found!"));
        return ProductMapper.toProductDTO(product);
    }

    //update product
    public ProductDTO updateProduct(Long id,ProductDTO productDTO){
        Product product=productRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Product not found!"));
        Category category=categoryRepository.findById(productDTO.getCategoryId())
                .orElseThrow(()->new RuntimeException("Category not found!"));

        product.setName(productDTO.getName());
        product.setDescription(productDTO.getDescription());
        product.setPrice(productDTO.getPrice());
        product.setCategory(category);

        productRepository.save(product);

        return ProductMapper.toProductDTO(product);

    }

    //delete product
    public String deleteProduct(Long id) {
        productRepository.deleteById(id);
        return "Product "+id+" has been deleted!";
    }
}
