<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Agri Marketplace Portal</title>

<meta name="viewport" content="width=device-width, initial-scale=1">

<style>

body{
    font-family: Arial;
    margin:0;
    background:#f5f5f5;
}

/* Navbar */

.navbar{
    background:#1a7431;
    color:white;
    padding:15px 30px;
    display:flex;
    justify-content:space-between;
    align-items:center;
}

.navbar a{
    color:white;
    text-decoration:none;
    margin-left:20px;
    font-weight:bold;
}

.navbar a:hover{
    color:#ffd60a;
}

/* Hero */

.hero{
    text-align:center;
    padding:100px 20px;
    background:linear-gradient(to right,#e8f5e9,#c8e6c9);
}

.hero h1{
    color:#1a7431;
    font-size:42px;
}

.hero p{
    color:#444;
    font-size:18px;
}

/* Button */

.btn{
    display:inline-block;
    margin-top:25px;
    padding:12px 30px;
    background:#1a7431;
    color:white;
    text-decoration:none;
    border-radius:30px;
    transition:0.3s;
}

.btn:hover{
    background:#155d27;
    transform:scale(1.1);
}

/* Features */

.features{
    display:flex;
    justify-content:center;
    flex-wrap:wrap;
    gap:25px;
    padding:60px 20px;
}

.feature-box{
    background:white;
    padding:25px;
    width:250px;
    border-radius:10px;
    box-shadow:0 5px 15px rgba(0,0,0,0.1);
    transition:0.4s;
}

.feature-box:hover{
    transform:translateY(-10px);
    box-shadow:0 10px 25px rgba(0,0,0,0.2);
}

.feature-box h3{
    color:#1a7431;
}

/* Stats Section */

.stats{
    background:#1a7431;
    color:white;
    display:flex;
    justify-content:center;
    gap:60px;
    padding:50px;
    text-align:center;
}

.stats h2{
    font-size:35px;
}

/* Footer */

footer{
    text-align:center;
    padding:20px;
    background:white;
    border-top:1px solid #ddd;
}

/* Mobile */

@media(max-width:768px){

.features{
flex-direction:column;
align-items:center;
}

.stats{
flex-direction:column;
gap:30px;
}

}

</style>
</head>

<body>

<!-- Navbar -->

<div class="navbar">
<h2>🌾 AMP</h2>

<div>
<a href="login.jsp">Login</a>
<a href="register.jsp">Register</a>
</div>

</div>


<!-- Hero -->

<div class="hero">

<h1>Agri Marketplace Portal</h1>

<p>Connect farmers directly with buyers and sell crops easily.</p>

<a href="register.jsp" class="btn">Get Started</a>

</div>


<!-- Features -->

<div class="features">

<div class="feature-box">
<h3>🌾 Sell Crops</h3>
<p>Farmers can list their crops and sell them online.</p>
</div>

<div class="feature-box">
<h3>🛒 Buy Products</h3>
<p>Buyers can purchase crops directly from farmers.</p>
</div>

<div class="feature-box">
<h3>🔒 Secure System</h3>
<p>Safe login and reliable transaction process.</p>
</div>

</div>


<!-- Stats -->

<div class="stats">

<div>
<h2 id="farmers">0</h2>
<p>Farmers</p>
</div>

<div>
<h2 id="buyers">0</h2>
<p>Buyers</p>
</div>

<div>
<h2 id="crops">0</h2>
<p>Crops Listed</p>
</div>

</div>


<!-- Footer -->

<footer>

<p>AMP - Agri Marketplace Portal © 2026</p>

</footer>


<script>

/* Counter Animation */

function counter(id, max){

let count = 0;

let interval = setInterval(function(){

count++;

document.getElementById(id).innerText = count;

if(count >= max){
clearInterval(interval);
}

},20)

}

counter("farmers",1200);
counter("buyers",850);
counter("crops",450);



/* Button interaction */

document.querySelector(".btn").addEventListener("click",function(){

alert("Redirecting to Registration Page 🚀");

});

</script>


</body>
</html>