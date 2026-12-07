package com.ecommerce.modules.cart.dto;

import java.time.LocalDateTime;
import java.util.UUID;

import com.ecommerce.util.CartStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CartDto {

	private UUID id;
	private CartStatus status;
	private LocalDateTime createdAt;
	private LocalDateTime updateAt;

}
