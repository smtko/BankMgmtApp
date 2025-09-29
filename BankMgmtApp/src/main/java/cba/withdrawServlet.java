package cba;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * Servlet implementation class withdrawServlet
 */
public class withdrawServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    public static DBops db = new DBops();
    /**
     * @see HttpServlet#HttpServlet()
     */
    public withdrawServlet() {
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
		HttpSession sessionObj = request.getSession(false);
		String accNo = (String) sessionObj.getAttribute("accNo");
		String amountString = request.getParameter("amount");
		int amount = 0;
		if(amountString != null)
		amount = Integer.parseInt(amountString);
		int result = db.withdraw(accNo, amount);
		if(result == 1)
		{
			response.sendRedirect("withdrawForm.jsp?status=1");
		}
		else if(result == 0)
		{
			response.sendRedirect("withdrawForm.jsp?status=0");
		}
		else if(result == 2)
		{
			response.sendRedirect("withdrawForm.jsp?status=2");
		}
		else if(result == 3)
		{
			response.sendRedirect("withdrawForm.jsp?status=3");
		}
	}

}
