package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Cart;
import model.User;
import service.UserService;

import java.io.IOException;
import java.util.List;

import dao.CartDao;
import dao.UsersDao;

/**
 * Servlet implementation class AdminUserServlet
 */
@WebServlet(name="AdminUserServlet",urlPatterns="/AdminUserServlet")
public class AdminUserServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	UserService userService=new UserService();   
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AdminUserServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
        UsersDao usersDao = new UsersDao();
        List<User> users = usersDao.getUserList();
        request.setAttribute("users",users);
        String userIdParam = request.getParameter("userId");
        String password = request.getParameter("password");

        if (userIdParam != null && !userIdParam.isEmpty()) {
            try {
                int userId = Integer.parseInt(userIdParam);
                User user = userService.LoginServlet(userId, password);
                if (user != null) {
                    HttpSession session = request.getSession();
                    if (session.getAttribute("userId") == null) {
                        session.setAttribute("userId", user.getId());
                    }
                }
            } catch (NumberFormatException e) {
                // 处理参数转换错误
                e.printStackTrace();
            }
        }
        
        request.getRequestDispatcher("user_management.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
