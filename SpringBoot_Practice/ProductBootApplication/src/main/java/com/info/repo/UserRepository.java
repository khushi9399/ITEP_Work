package com.info.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.info.entity.User;

public interface UserRepository extends JpaRepository<User, Integer>{

	Optional<User> findByUsername(String username);

}
