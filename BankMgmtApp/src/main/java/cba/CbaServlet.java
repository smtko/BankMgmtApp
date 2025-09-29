package cba;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * Servlet implementation class CbaServlet
 */
public class CbaServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    public static DBops db = new DBops();
    /**
     * @see HttpServlet#HttpServlet()
     */
    public CbaServlet() {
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
		String accNo = request.getParameter("accNo");
		String password = request.getParameter("pwd");
		String result = db.login(accNo, password);
		HttpSession session = request.getSession();
		if(result != "0")
		{
			session.setAttribute("accNo", result);
			session.setAttribute("loggedIn", true);
			response.sendRedirect("home.jsp?src=l");
		}
		else
		{
			request.setAttribute("status", "0");
			RequestDispatcher rd = request.getRequestDispatcher("index.jsp");
			rd.forward(request, response);
		}
	}

}
