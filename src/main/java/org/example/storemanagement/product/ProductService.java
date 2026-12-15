package org.example.storemanagement.product;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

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
    return mapper.toResponse(product);
  }

  public ProductResponse create(CreateProductRequest request) {

    var entityToSave = mapper.toEntity(request);

    ProductEntity savedEntity = repository.save(entityToSave);

    return mapper.toResponse(savedEntity);
  }

  @Transactional
  public ProductResponse updateProduct(
          Long id,
          UpdateProductRequest request
  ) {
    ProductEntity entity = repository.findById(id)
            .orElseThrow(() -> new ProductNotFoundException("Product not found by id = " + id));

    mapper.updateEntityProduct(entity, request);

    return mapper.toResponse(entity);
  }

  @Transactional
  public ProductResponse updateStock(
          Long id,
          UpdateStockRequest request
  ) {
    ProductEntity entity = repository.findById(id)
            .orElseThrow(() -> new ProductNotFoundException("Product not found by id = " + id));

    mapper.updateEntityStock(entity, request);
    return mapper.toResponse(entity);
  }

  @Transactional
  public void cancelActive(Long id) {
    ProductEntity entity = repository.findById(id)
            .orElseThrow(() -> new ProductNotFoundException("Product not found by id = " + id));
    entity.setActive(false);
    log.info("Successfully cancelled");
  }

  public List<ProductResponse> searchAllByFilter(ProductSearchFilter filter) {
    if (filter.minPrice() != null && filter.maxPrice() != null && filter.maxPrice().compareTo(filter.minPrice()) < 0) {
      throw new IllegalArgumentException("minPrice must not exceed maxPrice");
    }
    int pageSize = filter.size() != null ? filter.size() : 20;
    int pageNumber = filter.page() != null ? filter.page() : 0;
    Pageable pageable = Pageable.ofSize(pageSize).withPage(pageNumber);
    List<ProductEntity> allEntities = repository.searchAllByFilter(
            filter.name(),
            filter.minPrice(),
            filter.maxPrice(),
            filter.active(),
            pageable
    );
    return allEntities.stream()
            .map(mapper::toResponse)
            .toList();
  }
}
