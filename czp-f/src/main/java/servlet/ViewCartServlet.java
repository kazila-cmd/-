package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Cart;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import dao.CartDao;

/**
 * Servlet implementation class ViewCartServlet
 */
@WebServlet(name="ViewCartServlet",urlPatterns="/ViewCartServlet")
public class ViewCartServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ViewCartServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        Integer userId = (Integer) session.getAttribute("userId");
        if (userId == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        System.out.println("User ID from session: " + userId);

        CartDao cartDao = new CartDao();
        List<Cart> rawCartItems = cartDao.getCartItems(userId);

        Map<Integer, Cart> mergedCartItems = new HashMap<>();
        double totalPrice = 0.0;

        for (Cart item : rawCartItems) {
            int cartId = item.getCartId();
            if (mergedCartItems.containsKey(cartId)) {
                Cart existingItem = mergedCartItems.get(cartId);
                existingItem.setQuantity(existingItem.getQuantity() + item.getQuantity());
            } else {
                mergedCartItems.put(cartId, item);
            }
        }

        for (Cart item : mergedCartItems.values()) {
            totalPrice += item.getFruitPrice() * item.getQuantity();
        }

        request.setAttribute("cartItems", mergedCartItems.values());
        request.setAttribute("totalPrice", totalPrice);

        request.getRequestDispatcher("view_cart.jsp").forward(request, response);
    }


	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
