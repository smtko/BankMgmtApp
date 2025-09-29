<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%
  response.setHeader("Cache-Control","no-cache, no-store, must-revalidate"); // HTTP 1.1
  response.setHeader("Pragma","no-cache"); // HTTP 1.0
  response.setDateHeader ("Expires", 0); // Proxies
%>
    
<!DOCTYPE html>
<html>
  <head>
    <meta charset="ISO-8859-1" />
    <title>CBA - Login</title>
    <link rel="stylesheet" href="style.css" />
  </head>
  <body>
    <div id="header">
      <img id="logo" alt="logo" src="images/bankLogo.png" />
      <div id="textual">
        <h1>Central Bank of Asia</h1>
        <p>Serving over 30 nations</p>
      </div>
    </div>
    <div id="body">
      <div id="left">
        <p><big>Use an existing account</big></p>
        <br>
        <form action="CbaServlet" id="logInForm" method="post">
          <p>Account Number: </p>
          <input type="number" name="accNo" required>
          <p>Password: </p>
          <input type="password" name="pwd" required>
          <button class="btns">Log In</button>
        </form>
       	<% String error = (String) request.getAttribute("status");
	   if (error != null && error.equals("0")) {%>
	       <p style="color: red;">Invalid username or password</p>
   <% } %>
      </div>
      <div id="right">
        <p><big>Create a new profile with us</big></p>
        <br>
        <form action="RegisterServlet" id="newAccForm" method="post">
          <p>Full Name: </p>
          <input type="text" id="newAccName" name="name" required>
          <p>Mobile number: </p>
          <input type="number" name="mobile" id="newAccMob" required>
          <p>Choose Password: </p>
          <input type="password" name="newPwd" id="newAccPwd" required>
          <button class="btns">Create Account</button>
        </form>
        <% String status = request.getParameter("status");
           if("1".equals(status)) { %>
        	   <p style="color: red;">Invalid Name</p>
        <% }
           if("2".equals(status)) { %>
           	   <p style="color: red;">Invalid Mobile Number</p>
        <% }
           if("3".equals(status)) { %>
               <p style="color: red;">Invalid Password</p>
        <% }
           if("4".equals(status)) { %>
               <p style="color: red;">Server Error</p>
        <% } %>
      </div>
    </div>
  </body>
</html>
    