package com.example.training.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.training.entity.UserEntity;
import com.example.training.repository.LoginRepository;

@Service
public class LoginServices {

	@Autowired
	LoginRepository loginRepository;

	public UserEntity registerUser(UserEntity userEntity) {
		return loginRepository.save(userEntity);
	}
	
	public boolean validateUser(String username, String password)
	{
		UserEntity user = loginRepository.findByUserAndPassword(username,password);
		if(user!=null)
		{
			return true;
		}
		return false;
	}
}