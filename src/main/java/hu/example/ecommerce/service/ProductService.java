package hu.example.ecommerce.service;

import hu.example.ecommerce.dto.ProductDTO;
import org.openapitools.client.model.ProductRequest;

import java.util.List;

public interface ProductService {
    ProductDTO addProduct(ProductRequest product);

    ProductDTO getProductById(Long id);

    List<ProductDTO> getAllProducts();

    ProductDTO updateProduct(ProductRequest productDTO);

    void deleteProduct(Long id);
}
