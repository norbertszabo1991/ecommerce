package hu.example.ecommerce.dto.mapper;

import hu.example.ecommerce.dto.ProductDTO;
import hu.example.ecommerce.model.Product;
import jakarta.enterprise.context.ApplicationScoped;
import org.openapitools.client.model.ProductRequest;

import java.time.LocalDateTime;

@ApplicationScoped
public class ProductDTOMapper {

    public ProductDTO toDTO(Product product) {
        if (product == null) {
            return null;
        }

        return new ProductDTO(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getCreatedAt()
        );
    }

    public Product toEntity(ProductDTO dto) {
        if (dto == null) {
            return null;
        }

        Product product = new Product();
        product.setId(dto.id());
        product.setName(dto.name());
        product.setDescription(dto.description());
        product.setPrice(dto.price());

        if (dto.createdAt() != null) {
            product.setCreatedAt(dto.createdAt());
        }

        return product;
    }

    public ProductDTO fromRequest(ProductRequest request) {
        if (request == null) return null;
        return new ProductDTO(
                null, // id: új termék, még nincs
                request.getName(),
                request.getDescription(),
                request.getPrice().doubleValue(),
                LocalDateTime.now()
        );
    }
}
