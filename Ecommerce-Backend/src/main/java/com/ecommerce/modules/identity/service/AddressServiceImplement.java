package com.ecommerce.modules.identity.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ecommerce.modules.identity.dto.AddressDto;
import com.ecommerce.modules.identity.entity.Address;
import com.ecommerce.modules.identity.repository.AddressRepository;
import com.ecommerce.util.EntityMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AddressServiceImplement implements AddressService{

	private final AddressRepository addressRepository;
	private final EntityMapper entityMapper;
	
	private HttpHeaders headers = new HttpHeaders();
	
	@Override
	public ResponseEntity<Void> updateAddress(AddressDto addressDto) {
		Optional<Address> optional = addressRepository.findById(addressDto.getId());
		
		if (optional.isPresent()) {
			Address address = optional.get();
			
			if (addressDto.getHouseNumber()!=null && !addressDto.getHouseNumber().isBlank()) {
				address.setHouseNumber(addressDto.getHouseNumber());
			}
			if (addressDto.getArea()!=null && !addressDto.getArea().isBlank()) {
				address.setArea(addressDto.getArea());
			}
			if (addressDto.getCity()!=null && !addressDto.getCity().isBlank()) {
				address.setCity(addressDto.getCity());
			}
			if (addressDto.getState()!=null && !addressDto.getState().isBlank()) {
				address.setState(addressDto.getState());
			}
			if (addressDto.getCountry()!=null && !addressDto.getCountry().isBlank()) {
				address.setCountry(addressDto.getCountry());
			}
			if (addressDto.getPincode()!=null) {
				address.setPincode(addressDto.getPincode());
			}
			
			headers.add("message", "Address Updated.");
			return ResponseEntity.status(HttpStatus.OK).headers(headers).build();
			
		}
		
		headers.add("message", "Not a Valid User Address.");
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).headers(headers).build();
	}

	@Override
	public ResponseEntity<Void> removeAddress(UUID id) {
		
		Optional<Address> optional = addressRepository.findById(id);
		
		if (optional.isPresent()) {
			Address address = optional.get();
			addressRepository.delete(address);
			headers.add("message", "Address Removed");
			return ResponseEntity.status(HttpStatus.OK).headers(headers).build();
		}
		
		headers.add("message", "Address Not Found");
		return ResponseEntity.status(HttpStatus.NOT_FOUND).headers(headers).build();
	}

	@Override
	public ResponseEntity<AddressDto> getAddressById(UUID id) {
		
		Optional<Address> optional = addressRepository.findById(id);
		
		if (optional.isPresent()) {
			Address address = optional.get();
			headers.add("message", "Address fetched");
			AddressDto addressDto = entityMapper.convertEntityToAddressDto(address);
			return ResponseEntity.status(HttpStatus.OK).headers(headers).body(addressDto);
		}
		
		headers.add("message", "Address Not Found");
		return ResponseEntity.status(HttpStatus.NOT_FOUND).headers(headers).build();
	}

	@Override
	public ResponseEntity<List<AddressDto>> getAllAddress() {
				
		List<Address> addressList = addressRepository.findAll();
		List<AddressDto> dtoList = addressList.stream()
				.map(address -> entityMapper.convertEntityToAddressDto(address))
				.toList();
		
		headers.add("message", "Address List Fetched");
		
		return ResponseEntity.status(HttpStatus.OK).headers(headers).body(dtoList);
	}

}
