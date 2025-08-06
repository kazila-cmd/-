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

import dao.UsersDao;

/**
 * Servlet implementation class UserServlet
 */
@WebServlet(name="UserServlet",urlPatterns="/UserServlet")
public class UserServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	UsersDao usersDao = new UsersDao();
	UserService userService=new UserService();   
    /**
     * @see HttpServlet#HttpServlet()
     */
    public UserServlet() {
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
		

		String newUsername = request.getParameter("newUsername");
		String newPassword = request.getParameter("newPassword");
	    String userIdStr = request.getParameter("userId");

	    int userId = 0;
	    if (userIdStr != null && !userIdStr.isEmpty()) {
	        try {
	            userId = Integer.parseInt(userIdStr);
	        } catch (NumberFormatException e) {
	            request.setAttribute("fail_msg", "无效的用户ID");
	            return;
	        }
	    }
	    UserService userService = new UserService();
	    User user = userService.updateService(newUsername, newPassword, userId); // 直接用新的用户名和密码进行更新

	    if (user != null) {
	    	HttpSession session = request.getSession();
	        session.setAttribute("user", user);
	        session.setAttribute("userId", user.getId()); // 将用户ID存入会话
            session.setAttribute("username", user.getUsername()); // 将用户名存入会话
	        request.setAttribute("userId", user.getId());
	        request.setAttribute("username", user.getUsername());
	        request.getRequestDispatcher("usercenter.jsp").forward(request, response);
	    } else {
	        request.setAttribute("fail_msg", "更新用户信息失败");
	    }
	}
	
}
