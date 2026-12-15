package org.example.storemanagement.product;

import org.springframework.stereotype.Service;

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
    return mapper.toResponse(product);
  }

  public ProductResponse create(CreateProductRequest request) {

    var entityToSave = mapper.toEntity(request);

    ProductEntity savedEntity = repository.save(entityToSave);

    return mapper.toResponse(savedEntity);
  }
}
