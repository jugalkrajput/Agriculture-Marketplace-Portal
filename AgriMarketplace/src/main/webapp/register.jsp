<!DOCTYPE html>
<html>
<head>
<title>Register</title>

<style>

body{
font-family: Arial;
background: linear-gradient(135deg,#4facfe,#00f2fe);
height:100vh;
display:flex;
justify-content:center;
align-items:center;
}

.box{
background:white;
padding:35px;
border-radius:10px;
width:350px;
text-align:center;
box-shadow:0 10px 25px rgba(0,0,0,0.2);
}

input,select{
width:100%;
padding:12px;
margin:8px 0;
border-radius:6px;
border:1px solid #ccc;
}

input:focus,select:focus{
border-color:#4facfe;
box-shadow:0 0 5px #4facfe;
outline:none;
}

button{
width:100%;
padding:12px;
background:#4facfe;
color:white;
border:none;
border-radius:6px;
cursor:pointer;
font-size:16px;
}

button:hover{
background:#00c6ff;
transform:scale(1.05);
}

a{
display:block;
margin-top:15px;
text-decoration:none;
color:#4facfe;
}

</style>
</head>

<body>

<div class="box">

<h2>Create Account</h2>

<form action="AuthServlet" method="post">

<input type="hidden" name="action" value="register">

<input type="email" name="email" placeholder="Email" required>

<input type="password" name="password" placeholder="Password" required>

<select name="role">
<option value="Farmer">Farmer</option>
<option value="Buyer">Buyer</option>
</select>

<button type="submit">Register</button>

</form>

<a href="login.jsp">Already have an account? Login</a>

</div>

</body>
</html>