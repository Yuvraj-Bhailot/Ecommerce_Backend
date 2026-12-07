package com.ecommerce.modules.cart.dto;

import java.time.LocalDateTime;
import java.util.UUID;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CartItemDto {

	private UUID id;
	private Integer quantity;
	private LocalDateTime addedAt;
	
}
