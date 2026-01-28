<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.codegnan.model.Player" %>
<!DOCTYPE html>
<html>
<head>
<title>Players</title>
<style>
body{
   background:#f4f6f9;
   font-family:Segoe UI;
   padding:30px;
}
h1{text-align:center;}
table{
   width:85%;
   margin:auto;
   border-collapse:collapse;
   background:white;
   box-shadow:0 15px 30px rgba(0,0,0,.15);
}
th{
   background:#343a40;
   color:white;
   padding:12px;
}
td{
   padding:10px;
   text-align:center;
}
tr:hover{background:#e3f2fd;}
button{
   padding:6px 12px;
   border:none;
   border-radius:4px;
   cursor:pointer;
}
.edit{background:#ffc107;}
.delete{background:#dc3545;color:white;}
a{
   margin:15px;
   display:inline-block;
   text-decoration:none;
   font-weight:bold;
}
</style>
</head>
<body>

<h1>Player Dashboard</h1>

<table border="1">
<tr>
<th>ID</th>
<th>Player Name</th>
<th>Age</th>
<th>Team</th>

<% if("admin".equals(session.getAttribute("role"))){ %>
<th>Actions</th>
<% } %>
</tr>

<%
List<Player> players = (List<Player>)request.getAttribute("players");
for(Player p : players){
%>
<tr>
<td><%=p.getPid()%></td>
<td><%=p.getPname()%></td>
<td><%=p.getPage()%></td>
<td><%=p.getPteam()%></td>

<% if("admin".equals(session.getAttribute("role"))){ %>
<td>
<form action="edit-player" method="get" style="display:inline">
<input type="hidden" name="pid" value="<%=p.getPid()%>">
<button class="edit">Edit</button>
</form>

<form action="delete-player" method="post" style="display:inline">
<input type="hidden" name="pid" value="<%=p.getPid()%>">
<button class="delete">Delete</button>
</form>
</td>
<% } %>
</tr>
<% } %>

</table>

<center>
<% if("admin".equals(session.getAttribute("role"))){ %>
<a href="add-player">➕ Add Player</a>
<% } %>
<a href="logout">🚪 Logout</a>
</center>

</body>
</html>
