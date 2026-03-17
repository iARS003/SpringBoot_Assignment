<!DOCTYPE html>
<%@page import ="java.util.List" %>
<%@page import ="com.example.training.entity.Employee" %>
<html>
<head>
<meta charset="UTF-8">

<title>Home</title>

<link rel="stylesheet" href="/css/home.css">
</head>

<body>

<h1>Welcome to Home Page</h1>
<% 
	List<Employee> listOfEmp = (List<Employee>)request.getAttribute("emplist");
%>
<table>
	<tr>
		<th>ID</th>
		<th>Emp ID</th>
		<th>Name</th>
		<th>Email</th>
		<th>Contact Number</th>
		<th>City</th>
	</tr>
	<% for (Employee emp : listOfEmp){ %>
		<tr>
			<th><%=emp.getId()%></th>
			<th><%=emp.getEmpId()%></th>
			<th><%=emp.getEmpName()%></th>
			<th><%=emp.getEmpEmail()%></th>
			<th><%=emp.getEmpContactNo()%></th>
			<th><%=emp.getEmpCity()%></th>
		</tr>
		<%} %>
</table>
</body>
</html>