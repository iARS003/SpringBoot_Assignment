package com.example.training.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.training.entity.Employee;
import com.example.training.service.EmployeeServices;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class EmployeeController 
{
	@Autowired
	EmployeeServices empServices;
	
	
	
	@GetMapping("/allemp")
	public String getAllEmployees(HttpServletRequest request)
	{
		System.out.println("*****************************");
		List <Employee> listOfEmployees = empServices.getAllEmployees();
		for (Employee emp:listOfEmployees)
		{
			System.out.println("Emp : "+emp.getEmpName());
		}
		request.setAttribute("emplist", listOfEmployees);
		return "home.jsp";
	}
}
