package com.example.training;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class LoginController {
	
	@GetMapping("/")
	public String loginPage() {
		return "login.jsp";
	}
	
	@PostMapping("/login")
	public String validate(String user, String password) {
		System.out.println(user);
		System.out.println(password);
		if(user.isEmpty()||password.isEmpty())
			return "login.jsp";
		return "home.jsp";
	}
	
	
	@GetMapping("/sign-up")
	public String signUp() {
		
		return "register.jsp";
	}
	
	@GetMapping("/forgotpwd")
	public String forgotPassword() {
		
		return "forgot.jsp";
	}
	
	
	@PostMapping("/register")
	public String register(HttpServletRequest request){
		String empId = request.getParameter("empId");
		System.out.println("Emp Id : "+empId);
		return "home.jsp";
	}
}