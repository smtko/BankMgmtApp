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
  	<% HttpSession sessionObj = request.getSession(false);
  		if(sessionObj == null || sessionObj.getAttribute("loggedIn") == null)
  		{
  			response.sendRedirect("index.jsp");
  			return;
  		}
  		String accNo = (String) sessionObj.getAttribute("accNo");
  	%>
    <div id="header">
      <img id="logo" alt="logo" src="images/bankLogo.png" />
      <div id="textual">
        <h1>Central Bank of Asia</h1>
        <p>Serving over 30 nations</p>
      </div>
    </div>
    
    <% String src = request.getParameter("src");
    	if(src != null && src.equals("r")) { %>
    		<div id="info">
    			<p>Your account number is: <%=accNo %></p>
    		</div>
    <% } %>
    <div id="homeBody">
      <a href="withdrawForm.jsp">
        <div id="withdraw" class="card">
          <img src="images/withdraw.png" alt="withdraw" />
          <p>Withdraw</p>
        </div>
      </a>
      <a href="depositForm.jsp">
        <div id="deposit" class="card">
          <img src="images/donation.png" alt="deposit" />
          <p>&nbsp;Deposit</p>
        </div>
      </a>
      <a href="checkBalance.jsp">
        <div id="checkBal" class="card">
          <img src="images/checkBalance.png" alt="checkBalance" />
          <p>Check Balance</p>
        </div>
      </a>
      <a href="LogoutServlet">
        <div id="logout" class="card">
          <img src="images/logout.png" alt="Logout" />
          <p>Logout</p>
        </div>
      </a>
    </div>
    <div id="content">
    </div>
  </body>
</html>
    