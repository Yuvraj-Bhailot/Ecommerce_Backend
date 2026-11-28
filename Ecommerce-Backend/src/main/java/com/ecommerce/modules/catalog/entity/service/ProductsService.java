package com.ecommerce.modules.catalog.entity.service;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;

import com.ecommerce.modules.catalog.dto.ProductsDto;
import com.ecommerce.util.Status;

public interface ProductsService {

	public ResponseEntity<Void> createProduct(ProductsDto productsDto);
	public ResponseEntity<Void> updateProductDetails(ProductsDto productsDto);
	public ResponseEntity<Void> deleteProduct(UUID id);
	public ResponseEntity<ProductsDto> getProductById(UUID id);
	public ResponseEntity<List<ProductsDto>> getAllProducts();
	public ResponseEntity<List<ProductsDto>> getProductsByStatus(Status status);
	public ResponseEntity<List<ProductsDto>> getProductsBySellerId(UUID sellerId);

}