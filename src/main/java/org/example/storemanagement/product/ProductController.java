package org.example.storemanagement.product;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/products")
public class ProductController {
  private final ProductService service;

  public ProductController(ProductService service) {
    this.service = service;
  }

  @GetMapping("/{id}")
  public ResponseEntity<ProductResponse> getById(@PathVariable Long id) {
    log.info("Called getById with id={}", id);
    return ResponseEntity.status(HttpStatus.OK)
            .body(service.getById(id));
  }

  @GetMapping
  public ResponseEntity<List<ProductResponse>> searchByFilter(@Valid @ModelAttribute ProductSearchFilter filter) {
    log.info("Called searchByFilter");
    return ResponseEntity.status(HttpStatus.OK)
            .body(service.searchAllByFilter(filter));
  }


  @PostMapping
  public ResponseEntity<ProductResponse> create(@Valid @RequestBody CreateProductRequest request) {
    log.info("Called create");
    return ResponseEntity.status(HttpStatus.CREATED)
            .body(service.create(request));
  }

  @PutMapping("/{id}")
  public ResponseEntity<ProductResponse> updateProduct(
          @PathVariable Long id,
          @Valid @RequestBody UpdateProductRequest request
  ) {
    log.info("Called updateProduct with id={}, body={}", id, request);
    return ResponseEntity.status(HttpStatus.OK)
            .body(service.updateProduct(id, request));
  }

  @PatchMapping("/{id}/stock")
  public ResponseEntity<ProductResponse> updateStock(
          @PathVariable Long id,
          @Valid @RequestBody UpdateStockRequest request
  ) {
    log.info("Called updateStock with id={}, body={}", id, request);
    return ResponseEntity.status(HttpStatus.OK)
            .body(service.updateStock(id, request));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> cancelActive(@PathVariable Long id) {
    log.info("Called cancelActive with id={}", id);
    service.cancelActive(id);
    return ResponseEntity.status(HttpStatus.NO_CONTENT)
            .build();
  }
}
