package com.bitsnbytes.productlist.dto;

import com.bitsnbytes.productlist.entity.Product;
import lombok.*;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryDTO {

    private Long id;
    private String name;
    private List<ProductDTO> products;

}
