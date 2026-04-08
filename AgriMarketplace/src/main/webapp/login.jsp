<!DOCTYPE html>
<html>
<head>
<title>Agri Marketplace - Login</title>

<style>

body{
font-family: Arial;
background: linear-gradient(135deg,#4facfe,#00f2fe);
display:flex;
justify-content:center;
align-items:center;
height:100vh;
}

.box{
background:white;
padding:35px;
border-radius:10px;
width:320px;
text-align:center;
box-shadow:0 10px 25px rgba(0,0,0,0.2);
animation:fadeIn 1s;
}

h2{
margin-bottom:20px;
}

input{
width:100%;
padding:12px;
margin:8px 0;
border-radius:6px;
border:1px solid #ccc;
transition:0.3s;
}

input:focus{
border-color:#4facfe;
box-shadow:0 0 5px #4facfe;
outline:none;
}

button{
width:100%;
padding:12px;
background:#28a745;
color:white;
border:none;
border-radius:6px;
cursor:pointer;
font-size:16px;
transition:0.3s;
}

button:hover{
background:#1e7e34;
transform:scale(1.05);
}

a{
display:block;
margin-top:12px;
font-size:14px;
text-decoration:none;
color:#4facfe;
}

a:hover{
text-decoration:underline;
}

.error{
color:red;
font-size:14px;
margin-top:5px;
}

.password-box{
position:relative;
}

.show-pass{
position:absolute;
right:10px;
top:50%;
transform:translateY(-50%);
cursor:pointer;
font-size:13px;
color:#555;
}

@keyframes fadeIn{
from{
opacity:0;
transform:translateY(-20px);
}
to{
opacity:1;
transform:translateY(0);
}
}

</style>

<script>

function togglePassword(){
let pass=document.getElementById("password");

if(pass.type==="password"){
pass.type="text";
}
else{
pass.type="password";
}

}

</script>

</head>

<body>

<div class="box">

<h2>Login</h2>

<form action="AuthServlet" method="post">

<input type="hidden" name="action" value="login">

<input type="email" name="email" placeholder="Email" required>

<div class="password-box">
<input type="password" id="password" name="password" placeholder="Password" required>
<span class="show-pass" onclick="togglePassword()">Show</span>
</div>

<button type="submit">Login</button>

</form>

<p class="error">${error}</p>

<a href="register.jsp">New User? Register here</a>

</div>

</body>
</html>