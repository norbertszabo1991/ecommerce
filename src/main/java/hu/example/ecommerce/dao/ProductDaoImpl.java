package hu.example.ecommerce.dao;

import hu.example.ecommerce.dto.ProductDTO;
import hu.example.ecommerce.dto.mapper.ProductDTOMapper;
import hu.example.ecommerce.model.Product;
import hu.example.ecommerce.repository.ProductRepository;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;

import java.util.List;

@Stateless
public class ProductDaoImpl implements ProductDao {
    @Inject
    private ProductRepository productRepository;

    @Inject
    private ProductDTOMapper productDTOMapper;

    @Override
    public ProductDTO create(ProductDTO productDto) {
        Product product = productDTOMapper.toEntity(productDto);
        productRepository.save(product);
        return productDTOMapper.toDTO(product);
    }

    @Override
    public ProductDTO findById(Long id) {
        Product product = productRepository.findById(id);
        return productDTOMapper.toDTO(product);
    }

    @Override
    public List<ProductDTO> findAll() {
        return productRepository.findAll().stream()
                .map(productDTOMapper::toDTO)
                .toList();
    }

    @Override
    public ProductDTO update(ProductDTO productDTO) {
        return productDTOMapper.toDTO(productRepository.update(productDTOMapper.toEntity(productDTO)));
    }

    @Override
    public void delete(Long id) {
        Product product = productRepository.findById(id);
        if (product == null) {
            // exception-t vagy failuret kell dobni exception handlerrel elkapni és dobni egy httpnotfoundexceptiont így 404 lenne
        }
        productRepository.delete(product);
    }
}
