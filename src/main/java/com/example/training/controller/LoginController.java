package com.example.training.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.example.training.entity.UserEntity;
import com.example.training.service.LoginServices;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class LoginController {

	@Autowired
	LoginServices loginServices;

	@GetMapping("/")
	public String loginPage() {
		return "login.jsp";
	}

	@PostMapping("/login")
	public String validate(String user, String password) {
		String page = null;
		System.out.println("User : " + user);
		System.out.println("Password : " + password);

		boolean flag = loginServices.validateUser(user, password);
		if (flag)
		{
			page = "redirect:/allemp";
//			page="home.jsp";
			
		}
		else
			page = "login.jsp";

		return page;
	}

	@GetMapping("/register")
	public String registerPage(){
		return "register.jsp";
	}

	@PostMapping("/sign-up")
	public String signup(HttpServletRequest request) {

		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String user = request.getParameter("user");
		String password = request.getParameter("password");

		UserEntity userEntity = new UserEntity();

		userEntity.setName(name);
		userEntity.setEmail(email);
		userEntity.setUser(user);
		userEntity.setPassword(password);

		loginServices.registerUser(userEntity);

		return "redirect:/allemp";
	}

	@GetMapping("/forgotPassword")
	public String forgotPasswordPage() {
		return "forgotPassword.jsp";
	}

	@PostMapping("/resetpassword")
	public String resetPassword(String email,String newpassword,String confirmpassword) {

		if(newpassword.equals(confirmpassword)){
			System.out.println("Password reset successful for " + email);
			return "login.jsp";
		}

		return "forgotPassword.jsp";
	}
}