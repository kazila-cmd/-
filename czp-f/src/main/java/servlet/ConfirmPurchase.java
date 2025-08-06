package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Cart;
import model.Order;
import model.User;
import service.CartService;
import service.UserService;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dao.CartDao;
import dao.OrderDao;
import dao.UsersDao;

/**
 * Servlet implementation class ConfirmPurchase
 */
@WebServlet(name="ConfirmPurchase",urlPatterns="/ConfirmPurchase")
public class ConfirmPurchase extends HttpServlet {
	private static final long serialVersionUID = 1L;
	CartDao cartDao=new CartDao();   
	CartService cartService=new CartService();
	UsersDao usersDao = new UsersDao();
	UserService userService=new UserService();
	OrderDao orderDao = new OrderDao();
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ConfirmPurchase() {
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
		 	HttpSession session = request.getSession();     //获取session用户信息，通过request获取http对象
		    Integer userId = (Integer) session.getAttribute("userId");
		    if (userId == null) {
		        response.sendRedirect("login.jsp");
		        return;
		    }//判断是否能登陆
		    User user = userService.IDServlet(userId);
		    String userName = user.getUsername();  //获取用户信息
		    String[] selectedItems = request.getParameterValues("selectedItems");
		    if (selectedItems != null && selectedItems.length > 0) {
		        List<Order> orders = new ArrayList<>();
		        //遍历选中的购物车项目
		        for (String cartId : selectedItems) {
		            int cartItemId = Integer.parseInt(cartId);
		            Cart cartItem = cartService.getCartById(cartItemId);
		            
		            if (cartItem != null) {
		                Order order = new Order();
		                order.setUserId(userId);
		                order.setUserName(userName);
		                order.setFruitName(cartItem.getFruitName());
		                
		                order.setQuantity(cartItem.getQuantity());
		                
		                order.setTotalAmount(cartItem.getFruitPrice());//创建订单对象
		                //将订单添加到订单列表中
		                orders.add(order);
		                System.out.println("Cart ID: " + cartItem);
		                System.out.println("User ID: " + order.getUserId());
		                System.out.println("User Name: " + order.getUserName());
		                System.out.println("Fruit Name: " + order.getFruitName());
		                System.out.println("Quantity: " + order.getQuantity());
		                System.out.println("Total Amount: " + order.getTotalAmount());
		                boolean inserted = orderDao.insert(order);//添加订单到数据库
				        	if (!inserted) {
				        		response.sendRedirect("FruitsList");
				            	return;
				        	}
				        }
		               
		                
		            else {
		            	response.sendRedirect("login.jsp");
		            	return;
		            }
		        }

		        
		        
		        response.sendRedirect("OrderListServlet");
		    } else {
		        // 如果没有选择任何 cart_id，可以返回错误页面或其他处理
		        response.sendRedirect("errorPage.jsp");
		    }
	}
}
