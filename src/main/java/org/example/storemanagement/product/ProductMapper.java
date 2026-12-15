package org.example.storemanagement.product;

import org.example.storemanagement.product.dto.ProductResponse;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

  public ProductResponse toDomain(ProductEntity entity) {
    return new ProductResponse(
            entity.id,
            entity.name,
            entity.description,
            entity.price,
            entity.stockQuantity,
            entity.active
    );
  }

  public ProductEntity toEntity(ProductResponse response) {
    return new ProductEntity(
            response.id(),
            response.name(),
            response.description(),
            response.price(),
            response.stockQuantity(),
            response.active()
    );
  }
}
