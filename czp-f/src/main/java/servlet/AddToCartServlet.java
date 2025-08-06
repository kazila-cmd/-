package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Cart;
import service.FruitService;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import dao.CartDao;

/**
 * Servlet implementation class AddToCartServlet
 */
@WebServlet(name="AddToCartServlet",urlPatterns="/AddToCartServlet")
public class AddToCartServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	  
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AddToCartServlet() {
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
	    response.setContentType("text/plain; charset=UTF-8");
	    response.setCharacterEncoding("UTF-8");

	    Integer userId = (Integer) request.getSession().getAttribute("userId");//获取用户id
	    if (userId == null) {
	        response.sendRedirect("login.jsp");
	        return;
	    }

	    // 获取请求参数
	    int fruitId = Integer.parseInt(request.getParameter("fruitId"));
	    int quantity = Integer.parseInt(request.getParameter("quantity"));

	    // 创建 FruitService 类的实例
	    FruitService fruitService = new FruitService();

	    // 使用 FruitService 实例调用 getFruitName 和 getFruitPrice 方法
	    String fruitName = fruitService.getFruitName(fruitId);
	    double fruitPrice = fruitService.getFruitPrice(fruitId);

	    CartDao cartDAO = new CartDao();
	    cartDAO.addToCart(userId, fruitId, quantity, fruitName, fruitPrice);

	    
	    response.sendRedirect(request.getContextPath() + "/ViewCartServlet");
	}

}
