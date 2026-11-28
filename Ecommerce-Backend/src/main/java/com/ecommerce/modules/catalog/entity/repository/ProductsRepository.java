package com.ecommerce.modules.catalog.entity.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ecommerce.modules.catalog.entity.Products;

public interface ProductsRepository extends JpaRepository<Products, UUID> {

}