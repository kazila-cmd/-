package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.User;
import service.UserService;

import java.io.IOException;

/**
 * Servlet implementation class MessageServlet
 */
@WebServlet(name="MessageServlet",urlPatterns="/MessageServlet")
public class MessageServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	UserService userService=new UserService();   
    /**
     * @see HttpServlet#HttpServlet()
     */
    public MessageServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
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
	                        session.setAttribute("username", user.getUsername());
	                    }
	                    
	                }
	            } catch (NumberFormatException e) {
	                // 处理参数转换错误
	                e.printStackTrace();
	            }
	        }
	        
	        request.getRequestDispatcher("message.jsp").forward(request, response);  
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
