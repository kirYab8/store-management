package org.example.storemanagement.product;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface ProductRepository extends JpaRepository<ProductEntity, Long> {

  @Query("select p from ProductEntity p " +
          "where (:name is null or lower(p.name) like concat('%', lower(cast(:name as String)), '%')) " +
          "and (:min is null or p.price >= :min) " +
          "and (:max is null or p.price <= :max) " +
          "and (:active is null or p.active = :active) " +
          "order by p.id")
  List<ProductEntity> searchAllByFilter(
          @Param("name") String name,
          @Param("min") BigDecimal minPrice,
          @Param("max") BigDecimal maxPrice,
          @Param("active") Boolean active,
          Pageable pageable);
}
