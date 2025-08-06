package servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

import dao.FruitsDao;

/**
 * Servlet implementation class DeleteFruitServlet
 */
@WebServlet(name="DeleteFruitServlet",urlPatterns="/DeleteFruitServlet")
public class DeleteFruitServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	FruitsDao fruitsDao = new FruitsDao();   
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DeleteFruitServlet() {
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
		String fruitId = request.getParameter("fruitId");
	    boolean success = false;
	    try {
	        success = fruitsDao.deleteFruitById(Integer.parseInt(fruitId));  
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    if (success) {
	        response.sendRedirect(request.getContextPath() + "/fruit.jsp");
	    } else {
	        request.setAttribute("errorMessage", "删除失败，请重试");
	        RequestDispatcher dispatcher = request.getRequestDispatcher("/FruitsList");
	        dispatcher.forward(request, response);
	    }
	}

}
