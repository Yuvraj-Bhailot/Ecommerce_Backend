package com.ecommerce.util;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.ecommerce.modules.cart.dto.CartDto;
import com.ecommerce.modules.cart.dto.CartItemDto;
import com.ecommerce.modules.cart.entity.Cart;
import com.ecommerce.modules.cart.entity.CartItem;
import com.ecommerce.modules.catalog.dto.ProductVariantDto;
import com.ecommerce.modules.catalog.dto.ProductsDto;
import com.ecommerce.modules.catalog.entity.ProductVariant;
import com.ecommerce.modules.catalog.entity.Products;
import com.ecommerce.modules.identity.dto.AddressDto;
import com.ecommerce.modules.identity.dto.UsersDto;
import com.ecommerce.modules.identity.entity.Address;
import com.ecommerce.modules.identity.entity.Users;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class EntityMapper {

	private final ModelMapper modelMapper;
	
	// Identity Module
	public Users convertUsersDtoToEntity(UsersDto usersDto) {
		return modelMapper.map(usersDto, Users.class);
	}
	
	public UsersDto convertEntityToUsersDto(Users users) {
		return modelMapper.map(users, UsersDto.class);
	}
	
	public Address convertAddressDtoToEntity(AddressDto addressDto) {
		return modelMapper.map(addressDto, Address.class);
	}	
	
	public AddressDto convertEntityToAddressDto(Address address) {
		return modelMapper.map(address, AddressDto.class);
	}
	
	// Catalog Module
	public Products convertProductDtoToEntity(ProductsDto productsDto) {
		return modelMapper.map(productsDto, Products.class);
	}
	
	public ProductsDto convertEntityToProductDto(Products products) {
		return modelMapper.map(products, ProductsDto.class);
	}
	
	public ProductVariant convertProductVariantDtoToEntity(ProductVariantDto productVariantDto) {
		return modelMapper.map(productVariantDto, ProductVariant.class);
	}

	public ProductVariantDto convertEntityToProductVariantDto(ProductVariant productVariant) {
		return modelMapper.map(productVariant, ProductVariantDto.class);
	}
	
	// Cart Module
	public Cart convertCartDtoToEntity(CartDto cartDto) {
		return modelMapper.map(cartDto, Cart.class);
	}
	
	public CartDto convertEntityToCartDto(Cart cart) {
		return modelMapper.map(cart, CartDto.class);
	}
	
	public CartItem convertCartItemDtoToEntity(CartItemDto cartItemDto) {
		return modelMapper.map(cartItemDto, CartItem.class);
	}
	
	public CartItemDto convertEntityToCartItemDto(CartItem cartItem) {
		return modelMapper.map(cartItem, CartItemDto.class);
	}
	
}
