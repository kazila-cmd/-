package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Message;

import java.io.IOException;

import dao.MessageDao;

/**
 * Servlet implementation class PostMessageServlet
 */
@WebServlet(name="PostMessageServlet",urlPatterns="/PostMessageServlet")
public class PostMessageServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    MessageDao messageDAO = new MessageDao();   
    /**
     * @see HttpServlet#HttpServlet()
     */
    public PostMessageServlet() {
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
		 String messageContent = request.getParameter("message");
		    
		    // 获取当前用户信息
		    HttpSession session = request.getSession(false); // 不创建新会话
		    if (session != null) {
		        int userId = (int) session.getAttribute("userId");
		        String username = (String) session.getAttribute("username");
		        
		        // 创建 Message 对象或进行其他业务逻辑处理
		        Message message = new Message(userId, username, messageContent);
		        
		        // 调用 Service 层或 DAO 层方法，将留言存储到数据库
		        try {
		            boolean messageInserted = messageDAO.insertMessage(message); // 假设这是你的数据库操作方法
		            if (messageInserted) {
		                request.setAttribute("successMessage", "留言提交成功！");
		            } else {
		                request.setAttribute("errorMessage", "留言提交失败，请稍后再试。");
		            }
		        } catch (Exception e) {
		            e.printStackTrace();
		            request.setAttribute("errorMessage", "留言提交失败，请稍后再试。");
		        }
		    } else {
		        // 如果未登录，可以根据业务需求处理，例如重定向到登录页面
		        request.setAttribute("errorMessage", "用户未登录，请登录后再提交留言。");
		    }
		    
		    // 重定向回留言页面
		    request.getRequestDispatcher("message.jsp").forward(request, response);
	}

}
