package servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.User;
import service.UserService;

import java.io.IOException;
import java.sql.SQLException;

import dao.UsersDao;

/**
 * Servlet implementation class DeleteUserServlet
 */
@WebServlet(name="DeleteUserServlet",urlPatterns="/DeleteUserServlet")
public class DeleteUserServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	UserService userService=new UserService();   
	UsersDao usersDao = new UsersDao();
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DeleteUserServlet() {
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
		String userId = request.getParameter("userId");
	    boolean success = false;
	    try {
	        success = usersDao.deleteUserById(Integer.parseInt(userId));  // 假设deleteUserById方法按ID删除用户
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    if (success) {
	        response.sendRedirect(request.getContextPath() + "/admin.jsp");
	    } else {
	        request.setAttribute("errorMessage", "删除失败，请重试");
	        RequestDispatcher dispatcher = request.getRequestDispatcher("/adminUserServlet");
	        dispatcher.forward(request, response);
	    }
	}

}
