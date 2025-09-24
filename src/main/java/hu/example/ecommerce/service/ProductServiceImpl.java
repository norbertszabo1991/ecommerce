package hu.example.ecommerce.service;

import hu.example.ecommerce.dao.ProductDao;
import hu.example.ecommerce.dto.ProductDTO;
import hu.example.ecommerce.dto.mapper.ProductDTOMapper;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import org.openapitools.client.model.ProductRequest;

import java.util.List;
@Stateless
public class ProductServiceImpl implements ProductService {
    @Inject
    private ProductDao productDAO;

    @Inject
    private ProductDTOMapper productDTOMapper;

    public ProductDTO addProduct(ProductRequest product) {
        ProductDTO productDTO = productDTOMapper.fromRequest(product);
        return productDAO.create(productDTO);
    }

    public ProductDTO getProductById(Long id) {
        return productDAO.findById(id);
    }

    public List<ProductDTO> getAllProducts() {
        return productDAO.findAll();
    }

    public ProductDTO updateProduct(ProductRequest productRequest) {
        return productDAO.update(productDTOMapper.fromRequest(productRequest));
    }

    public void deleteProduct(Long id) {
        productDAO.delete(id);
    }
}
