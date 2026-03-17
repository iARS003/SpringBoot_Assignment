<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register</title>
</head>

<body>

<h2>Register</h2>

<form action="sign-up" method="post">

Name :
<input type="text" name="name"><br><br>

Email :
<input type="email" name="email"><br><br>

Username :
<input type="text" name="user"><br><br>

Password :
<input type="password" name="password"><br><br>


<input type="submit" value="Register" onclick="this.disabled=true; this.form.submit();">
<input type="reset" value="Reset">

</form>

</body>
</html>