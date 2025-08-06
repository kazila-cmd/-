 package servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.User;

import java.io.IOException;

import dao.UsersDao;

/**
 * Servlet implementation class RegisterServlet
 */
@WebServlet(name="RegisterServlet",urlPatterns="/RegisterServlet")
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;  
	UsersDao usersDao = new UsersDao();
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
		int accountId = Integer.parseInt(request.getParameter("accountId"));
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        boolean isAdmin = Boolean.parseBoolean(request.getParameter("isAdmin"));

        
		// 调用UsersDAO的添加用户方法
        boolean success = usersDao.addUser(accountId, username, password, isAdmin);

        if (success) {
            // 注册成功，跳转到login.jsp
        	response.setContentType("text/html");
            response.getWriter().println("<h2>注册成功！</h2>");
            response.setHeader("Refresh", "3; URL=login.jsp");
        } else {
            // 注册失败，返回register.jsp，并显示错误消息
            request.setAttribute("errorMessage", "注册失败，请重试");
            RequestDispatcher dispatcher = request.getRequestDispatcher("register.jsp");
            dispatcher.forward(request, response);
        }
	}

}
