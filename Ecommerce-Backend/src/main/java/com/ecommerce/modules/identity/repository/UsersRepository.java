package com.ecommerce.modules.identity.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.modules.identity.entity.Users;
import com.ecommerce.util.Status;

public interface UsersRepository extends JpaRepository<Users, UUID>{

	Optional<Users> findByEmail(String email);
	Optional<Users> findByPhone(Long phone);
	List<Users> findByStatus(Status status);
	
}
