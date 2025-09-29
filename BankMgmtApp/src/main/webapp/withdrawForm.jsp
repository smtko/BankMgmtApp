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
  %>
    <div id="header">
      <img id="logo" alt="logo" src="images/bankLogo.png" />
      <div id="textual">
        <h1>Central Bank of Asia</h1>
        <p>Serving over 30 nations</p>
      </div>
    </div>
    <div id="wFormContainer">
      <form action="withdrawServlet" method="post" id="withdrawForm">
        <label for="withdraw">Enter amount to withdraw: </label>
        <input type="number" name="amount" id="withdraw" required/>
        <button type="submit" id="withdrawBtn">Withdraw</button>
        <% String status = request.getParameter("status"); 
      	 if(status != null && status.equals("1")) { %>
      		 <p style="color: green;">Withdrawal Successful</p>
        <% }
      	 else if(status != null && status.equals("2")) { %>
      	 	 <p style="color: red;">Not enough balance!</p>
        <% }
      	 else if(status != null && status.equals("3")) { %>
      		 <p style="color: red;">Amount can't be negative or zero!</p>
      	<% }
      	 else if(status != null && status.equals("0")) { %>
      		 <p style="color: red;">Server Error!</p>
      	<% } %>
      </form>
    </div>
  </body>
</html>
    