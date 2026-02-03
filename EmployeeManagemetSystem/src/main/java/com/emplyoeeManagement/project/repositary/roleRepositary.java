package com.emplyoeeManagement.project.repositary;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.emplyoeeManagement.project.entity.Role;

public interface roleRepositary extends JpaRepository<Role, Integer> {

	 Optional<Role> findByName(String name);
	
}
