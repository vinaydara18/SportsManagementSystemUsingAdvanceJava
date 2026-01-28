<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<title>Add Player</title>
<style>
body{
   background: linear-gradient(120deg,#a8e063,#56ab2f);
   font-family:Segoe UI;
   display:flex;
   justify-content:center;
   align-items:center;
   height:100vh;
}
.card{
   background:#fff;
   padding:35px;
   width:360px;
   border-radius:15px;
   box-shadow:0 20px 40px rgba(0,0,0,.25);
}
h1{text-align:center;color:#2e7d32;}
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
   background:#2e7d32;
   color:#fff;
   border:none;
   border-radius:6px;
   font-size:16px;
}
a{
   display:block;
   margin-top:15px;
   text-align:center;
   text-decoration:none;
   color:#2e7d32;
}
</style>
</head>
<body>

<div class="card">
<h1>Add Player</h1>

<form action="add-player" method="post">
   <input type="text" name="pname" placeholder="Player Name" required>
   <input type="number" name="page" placeholder="Age" required>
   <input type="text" name="pteam" placeholder="Team" required>
   <button>Add Player</button>
</form>

<a href="players">← Back</a>
</div>

</body>
</html>
