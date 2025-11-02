package com.lee.commerce.productdomain.repository;

import com.lee.commerce.productdomain.common.enums.ProductCategory;
import com.lee.commerce.productdomain.entity.Product;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

  Optional<Product> findByName(String name);
  Optional<Product> findByProductCategory(ProductCategory productCategory);



}
