package com.ecommerce.modules.cart.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import com.ecommerce.modules.catalog.entity.Products;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class CartItem {

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;
	private Integer quantity;
	private Double price;
	@Column(name = "added_at")
	private LocalDateTime addedAt;

	@OneToOne
	private Products product;
	
}
