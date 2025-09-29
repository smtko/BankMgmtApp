package cba;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * Servlet implementation class RegisterServlet
 */
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    public static DBops db = new DBops();
    /**
     * @see HttpServlet#HttpServlet()
     */
    public RegisterServlet() {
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
		String name = request.getParameter("name");
		String mobile = request.getParameter("mobile");
		String password = request.getParameter("newPwd");
		String status = db.signup(name, mobile, password);
		HttpSession session = request.getSession();
		if(status.length() == 8)
		{
			session.setAttribute("accNo", status);
			session.setAttribute("loggedIn", true);
			response.sendRedirect("home.jsp?src=r");
		}
		else if(status.equals("Invalid Name")) response.sendRedirect("index.jsp?status=1");
		else if(status.equals("Invalid Mobile Number")) response.sendRedirect("index.jsp?status=2");
		else if(status.equals("Invalid Password")) response.sendRedirect("index.jsp?status=3");
		else response.sendRedirect("index.jsp?status=4");
	}

}
