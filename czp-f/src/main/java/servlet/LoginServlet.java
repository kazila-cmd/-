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
 * Servlet implementation class LoginServlet
 */
@WebServlet(name="LoginServlet",urlPatterns="/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	UsersDao usersDao = new UsersDao();
	UserService userService=new UserService();
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoginServlet() {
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
		String userIdStr = request.getParameter("userId");
		String password = request.getParameter("password");
		String role = request.getParameter("role"); // 获取角色

		try {
		    int userId = Integer.parseInt(userIdStr);

		    // 进行登录验证
		    User user = userService.LoginServlet(userId, password); 

		    if (user != null) {
		        HttpSession session = request.getSession();
		        session.setAttribute("userId", user.getId()); 
		        session.setAttribute("username", user.getUsername()); 
		        
		        if ("admin".equals(role)) { // 如果选择的角色是管理员
		            boolean isAdmin = userService.validateUserAdminStatus(userId);
		            if (isAdmin) {
		                session.setAttribute("isAdmin", true);
		                response.sendRedirect("admin.jsp");
		            } else {
		                // 如果选择了管理员角色但不是管理员，处理方式可以根据需求决定
		                request.setAttribute("fail_msg", "您选择了管理员角色，但您不是管理员");
		                request.getRequestDispatcher("login.jsp").forward(request, response);
		            }
		        } else { // 默认为普通用户
		            session.setAttribute("isAdmin", false);
		            response.sendRedirect("FruitsList"); // 重定向到普通用户页面
		        }
		    } else {
		        request.setAttribute("fail_msg", "用户ID或密码错误");
		        request.getRequestDispatcher("login.jsp").forward(request, response);
		    }
		} catch (NumberFormatException e) {
		    request.setAttribute("fail_msg", "用户ID格式不正确");
		    request.getRequestDispatcher("login.jsp").forward(request, response);
		}

	}
}

