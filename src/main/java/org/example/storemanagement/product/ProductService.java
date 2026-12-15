package org.example.storemanagement.product;

import lombok.extern.slf4j.Slf4j;
import org.example.storemanagement.product.dto.ProductResponse;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class ProductService {
  private final ProductRepository repository;
  private final ProductMapper mapper;

  public ProductService(ProductRepository repository, ProductMapper mapper) {
    this.repository = repository;
    this.mapper = mapper;
  }

  public ProductResponse getById(Long id) {
    ProductEntity product = repository.findById(id)
            .orElseThrow(() -> new ProductNotFoundException("Product not found by id = " + id));
    return mapper.toDomain(product);
  }

}
