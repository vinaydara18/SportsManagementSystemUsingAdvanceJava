<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.codegnan.model.Player" %>
<%
Player player = (Player) request.getAttribute("player");
%>
<!DOCTYPE html>
<html>
<head>
<title>Edit Player</title>
<style>
body{
   background:linear-gradient(120deg,#ffb347,#ffcc33);
   font-family:Segoe UI;
   display:flex;
   justify-content:center;
   align-items:center;
   height:100vh;
}
.box{
   background:#fff;
   padding:35px;
   width:360px;
   border-radius:15px;
   box-shadow:0 20px 40px rgba(0,0,0,.25);
}
h1{text-align:center;color:#ef6c00;}
input{
   width:100%;
   padding:10px;
   margin:8px 0;
   border-radius:6px;
   border:1px solid #ccc;
}
button{
   width:100%;
   margin-top:15px;
   padding:10px;
   background:#ef6c00;
   color:white;
   border:none;
   border-radius:6px;
   font-size:16px;
}
a{
   display:block;
   text-align:center;
   margin-top:15px;
   text-decoration:none;
   color:#ef6c00;
}
</style>
</head>
<body>

<div class="box">
<h1>Edit Player</h1>

<form action="edit-player" method="post">

<input type="hidden" name="pid" value="<%=player.getPid()%>">

<input type="text" name="pname" value="<%=player.getPname()%>" required>

<input type="number" name="page" value="<%=player.getPage()%>" required>

<input type="text" name="pteam" value="<%=player.getPteam()%>" required>

<button>Update Player</button>
</form>

<a href="players">← Back</a>
</div>

</body>
</html>
