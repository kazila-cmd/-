package servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Order;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import dao.OrderDao;

/**
 * Servlet implementation class OrderManagementServlet
 */
@WebServlet(name="OrderManagementServlet",urlPatterns="/OrderManagementServlet")
public class OrderManagementServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	OrderDao orderDAO = new OrderDao();   
    /**
     * @see HttpServlet#HttpServlet()
     */
    public OrderManagementServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		
	
		HttpSession session = request.getSession();
        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        OrderDao orderDao = new OrderDao(); // 假设有一个OrderDao用于处理订单数据访问
        List<Order> orders = orderDao.getOrderList(); // 获取特定用户的订单列表

        request.setAttribute("orders", orders); // 将订单列表存储在request属性中

        RequestDispatcher dispatcher = request.getRequestDispatcher("order.jsp");
        dispatcher.forward(request, response); // 转发到订单确认页面
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
