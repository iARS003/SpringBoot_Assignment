package com.example.training.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.training.entity.UserEntity;

@Repository
public interface LoginRepository extends JpaRepository<UserEntity, Integer> 
{
	UserEntity findByUserAndPassword(String user, String password);
}