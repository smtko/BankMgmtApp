<%@page import="cba.DBops"%>
<%@page import="cba.Account"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html lang="en">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Document</title>
    <link rel="stylesheet" href="style.css" />
  </head>
  <body>
  <%
  	HttpSession sessionObj = request.getSession(false);
	if(sessionObj == null || sessionObj.getAttribute("loggedIn") == null)
	{
		response.sendRedirect("index.jsp");
		return;
	}
	String accNo = "";
	if(sessionObj != null)
	{
		accNo = (String) sessionObj.getAttribute("accNo");
	}
  	DBops db = new DBops();
  	Account acc = db.getData(accNo);
  	
  	String name = acc != null ? acc.name : "";
  	String mobile = acc != null ? acc.mobile : "";
  	int balance = acc != null ? acc.balance : 0;
  %>
    <div id="header">
      <img id="logo" alt="logo" src="images/bankLogo.png" />
      <div id="textual">
        <h1>Central Bank of Asia</h1>
        <p>Serving over 30 nations</p>
      </div>
    </div>
    <div id="checkBalContent">
    	<p>Hello, <%=name %></p>
    	<p>Account Number = <%=accNo %></p>
    	<p>Your account balance is: <%=balance %></p>
    	<hr>
    </div>
  </body>
</html>
    