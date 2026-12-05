<%@ page contentType="text/html;charset=UTF-8" %><%
if (session.getAttribute("farmerId") == null) { response.sendRedirect("login.html"); return; }
String farmerName = (String) session.getAttribute("farmerName");
%>
<!DOCTYPE html><html><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1"><title>Dashboard</title><link rel="stylesheet" href="style.css"></head>
<body><main class="panel wide"><nav><b>🌱 Smart Agriculture</b><a href="logout">Logout</a></nav><p class="tag">FARMER DASHBOARD</p>
<h1>Welcome, <%= farmerName %>!</h1><p>Manage your farm records from here.</p><div class="cards">
<article><h2>🌾 Crop Records</h2><p>Add and view your crop details.</p><a class="btn" href="crops">Manage Crops</a></article>
<article><h2>🌦 Weather</h2><p>Weather information module can be added later.</p></article>
<article><h2>🧪 Soil & Fertilizer</h2><p>Soil and fertilizer modules can be added later.</p></article></div></main></body></html>
