package com.ecommerce.modules.identity.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ecommerce.modules.identity.dto.AddressDto;
import com.ecommerce.modules.identity.dto.UsersDto;
import com.ecommerce.modules.identity.entity.Address;
import com.ecommerce.modules.identity.entity.Users;
import com.ecommerce.modules.identity.repository.UsersRepository;
import com.ecommerce.util.EntityMapper;
import com.ecommerce.util.Status;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsersServiceImplement implements UsersService {

	private final UsersRepository usersRepository;
	private final EntityMapper entityMapper;

	private HttpHeaders headers = new HttpHeaders();

	@Override
	public ResponseEntity<Void> createUser(UsersDto usersDto) {

		Users user = entityMapper.convertUsersDtoToEntity(usersDto);
		
		user.setStatus(Status.ACTIVE);
		user.setCreatedAt(LocalDateTime.now());
		
		usersRepository.save(user);

		headers.add("message", "User Created");
		return ResponseEntity.status(HttpStatus.OK).headers(headers).build();
	}

	@Override
	public ResponseEntity<Void> updateUserDetails(UsersDto usersDto) {
		Optional<Users> optional = usersRepository.findById(usersDto.getId());
		
		if (optional.isPresent()) {
			Users user = optional.get();
			
			if (usersDto.getEmail()!=null && usersDto.getEmail().isBlank()) {
				user.setEmail(usersDto.getEmail());
			}
			if (usersDto.getName()!=null && usersDto.getName().isBlank()) {
				user.setName(usersDto.getName());
			}
			if (usersDto.getPhone()!=null) {
				user.setPhone(usersDto.getPhone());
			}
			
			user.setUpdateAt(LocalDateTime.now());
			
			headers.add("message", "User Details Updated");
			return ResponseEntity.status(HttpStatus.OK).headers(headers).build();
		}
		
		headers.add("message", "Not a Valid User");
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).headers(headers).build();
	}

	@Override
	public ResponseEntity<Void> deleteUser(UUID id) {
		Optional<Users> optional = usersRepository.findById(id);
		
		if (optional.isPresent()) {
			Users user = optional.get();
			
			usersRepository.delete(user);
			
			headers.add("message", "User Deleted");
			return ResponseEntity.status(HttpStatus.NO_CONTENT).headers(headers).build();
		}
		
		headers.add("message", "User Not Found");
		return ResponseEntity.status(HttpStatus.NOT_FOUND).headers(headers).build();
	}

	@Override
	public ResponseEntity<UsersDto> getUserById(UUID id) {
		Optional<Users> optional = usersRepository.findById(id);
		
		if (optional.isPresent()) {
			Users user = optional.get();
			
			UsersDto userDto = entityMapper.convertEntityToUsersDto(user);
			
			headers.add("message", "User Found");
			return ResponseEntity.status(HttpStatus.OK).headers(headers).body(userDto);
		}
		
		headers.add("message", "User Not Found");
		return ResponseEntity.status(HttpStatus.NOT_FOUND).headers(headers).build();
	}

	@Override
	public ResponseEntity<List<UsersDto>> getAllUsers() {
		List<Users> userList = usersRepository.findAll();

		List<UsersDto> dtoList = userList.stream()
				.map(user -> entityMapper.convertEntityToUsersDto(user))
				.toList();

		headers.add("message", "Users List Fetched");
		return ResponseEntity.status(HttpStatus.OK).headers(headers).body(dtoList);
	}

	@Override
	public ResponseEntity<UsersDto> getUserByEmail(String email) {
		Optional<Users> optional = usersRepository.findByEmail(email);

		if (optional.isPresent()) {
			Users user = optional.get();

			UsersDto usersDto = entityMapper.convertEntityToUsersDto(user);

			headers.add("message", "User Found");
			return ResponseEntity.status(HttpStatus.OK).headers(headers).body(usersDto);
		}

		headers.add("message", "No User Found");
		return ResponseEntity.status(HttpStatus.NOT_FOUND).headers(headers).build();
	}

	@Override
	public ResponseEntity<UsersDto> getUserByPhone(Long phone) {
		Optional<Users> optional = usersRepository.findByPhone(phone);

		if (optional.isPresent()) {
			Users user = optional.get();

			UsersDto usersDto = entityMapper.convertEntityToUsersDto(user);

			headers.add("message", "User Found");
			return ResponseEntity.status(HttpStatus.OK).headers(headers).body(usersDto);
		}

		headers.add("message", "No User Found");
		return ResponseEntity.status(HttpStatus.NOT_FOUND).headers(headers).build();
	}

	@Override
	public ResponseEntity<List<UsersDto>> getUsersByStatus(Status status) {
		List<Users> userList = usersRepository.findByStatus(status);

		List<UsersDto> dtoList = userList.stream().map(user -> entityMapper.convertEntityToUsersDto(user)).toList();

		headers.add("message", "Users List Fetched");
		return ResponseEntity.status(HttpStatus.OK).headers(headers).body(dtoList);
	}

	@Override
	public ResponseEntity<Void> saveAddress(String email, AddressDto addressDto) {
		Optional<Users> optional = usersRepository.findByEmail(email);

		if (optional.isPresent()) {
			Users user = optional.get();

			Address address = entityMapper.convertAddressDtoToEntity(addressDto);

			user.setAddress(address);

			usersRepository.save(user);

			headers.add("message", "Address Saved For User");
			return ResponseEntity.status(HttpStatus.OK).headers(headers).build();
		}

		headers.add("message", "Invalid User Email, User Not Found");
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).headers(headers).build();
	}

}
