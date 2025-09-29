package cba;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * Servlet implementation class depositServlet
 */
public class depositServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    public static DBops db = new DBops();
    /**
     * @see HttpServlet#HttpServlet()
     */
    public depositServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String amountString = request.getParameter("amount");
		int amount = 0;
		if(amountString != null)
		amount = Integer.parseInt(amountString);
		
		HttpSession sessionObj = request.getSession(false);
		String accNo = (String) sessionObj.getAttribute("accNo");
		
		int statusCode = db.deposit(accNo, amount);
		if(statusCode == 1)
		{
			response.sendRedirect("depositForm.jsp?status=1");
		}
		else if(statusCode == 2)
		{
			response.sendRedirect("depositForm.jsp?status=2");
		}
		else if(statusCode == 0)
		{
			response.sendRedirect("depositForm.jsp?status=0");
		}
	}

}
