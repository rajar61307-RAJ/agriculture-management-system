<%@ page contentType="text/html;charset=UTF-8" %><%@ page import="java.util.List,com.example.AppData" %><%
if (session.getAttribute("farmerId") == null) { response.sendRedirect("login.html"); return; }
List<AppData.Crop> crops = (List<AppData.Crop>) request.getAttribute("crops");
%>
<!DOCTYPE html><html><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1"><title>Crop Management</title><link rel="stylesheet" href="style.css"></head>
<body><main class="panel wide"><a href="dashboard">← Dashboard</a><h1>Crop Management</h1><h2>Add crop</h2>
<form method="post" action="crops" class="gridform"><div><label>Crop name *</label><input name="cropName" required placeholder="e.g. Rice"></div>
<div><label>Season</label><input name="season" placeholder="Kharif / Rabi"></div><div><label>Land (acres)</label><input type="number" min="0" step="0.01" name="landAcres"></div>
<div><label>Sowing date</label><input type="date" name="sowingDate"></div><div class="full"><label>Notes</label><input name="notes"></div><div class="full"><button>Save Crop</button></div></form>
<h2>My crop records</h2><div class="tablewrap"><table><tr><th>Crop</th><th>Season</th><th>Land (acres)</th><th>Sowing date</th><th>Notes</th></tr>
<% if (crops == null || crops.isEmpty()) { %><tr><td colspan="5">No crop records yet.</td></tr><% } else { for (AppData.Crop c : crops) { %>
<tr><td><%= c.name %></td><td><%= c.season %></td><td><%= c.acres %></td><td><%= c.sowingDate %></td><td><%= c.notes %></td></tr><% }} %>
</table></div></main></body></html>
