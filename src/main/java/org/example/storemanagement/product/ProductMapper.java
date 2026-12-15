package org.example.storemanagement.product;

import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

  public ProductResponse toResponse(ProductEntity entity) {
    return new ProductResponse(
            entity.getId(),
            entity.getName(),
            entity.getDescription(),
            entity.getPrice(),
            entity.getStockQuantity(),
            entity.getActive()
    );
  }

  public ProductEntity toEntity(CreateProductRequest request) {
    return new ProductEntity(
            null,
            request.name(),
            request.description(),
            request.price(),
            request.stockQuantity(),
            true
    );
  }

  public void updateEntityProduct(ProductEntity entity, UpdateProductRequest request) {
    entity.setName(request.name());
    entity.setDescription(request.description());
    entity.setPrice(request.price());
  }

  public void updateEntityStock(ProductEntity entity, UpdateStockRequest request) {
    entity.setStockQuantity(request.stockQuantity());
  }
}
