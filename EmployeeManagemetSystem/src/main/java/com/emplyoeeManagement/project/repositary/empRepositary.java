package com.emplyoeeManagement.project.repositary;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.emplyoeeManagement.project.entity.User;

@Repository
public interface empRepositary extends JpaRepository<User, Integer> {

}
