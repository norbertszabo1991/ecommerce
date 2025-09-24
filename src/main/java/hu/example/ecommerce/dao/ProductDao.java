package hu.example.ecommerce.dao;

import hu.example.ecommerce.dto.ProductDTO;

import java.util.List;

public interface ProductDao {

    ProductDTO create(ProductDTO productDto);

    ProductDTO findById(Long id);
    List<ProductDTO> findAll();
    ProductDTO update(ProductDTO product);
    void delete(Long id);
}