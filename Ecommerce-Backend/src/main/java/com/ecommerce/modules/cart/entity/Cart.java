package com.ecommerce.modules.cart.entity;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import com.ecommerce.modules.identity.entity.Users;
import com.ecommerce.util.CartStatus;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Cart {

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;
	@Enumerated(EnumType.STRING)
	private CartStatus status;
	@Column(name = "created_at")
	private LocalDateTime createdAt;
	@Column(name = "update_at")
	private LocalDateTime updateAt;
	
	@OneToOne
	private Users user;
	
	@OneToMany(cascade = CascadeType.REMOVE)
	private List<CartItem> cartItems;
	
}
