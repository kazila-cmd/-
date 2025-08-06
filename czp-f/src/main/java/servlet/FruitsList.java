package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Fruit;
import model.Page;
import model.User;
import service.UserService;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import dao.FruitsDao;
import dao.UsersDao;

/**
 * Servlet implementation class FruitsList
 */
@WebServlet(name="FruitsList",urlPatterns="/FruitsList")
public class FruitsList extends HttpServlet {
	private static final long serialVersionUID = 1L;
	FruitsDao fruitsDao = new FruitsDao();
	UserService userService=new UserService();
	UsersDao usersDao = new UsersDao();
    /**
     * @see HttpServlet#HttpServlet()
     */
    public FruitsList() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Page page = new Page();
		int currentPage = 1;
		if(request.getParameter("currentPage")!=null)
		    currentPage =Integer.parseInt(request.getParameter("currentPage"));
		if(currentPage<1)
			currentPage=1;
		page.setCurrentPage(currentPage);
		request.setAttribute("p", page);
		int fruitCount;
		try {
			fruitCount = fruitsDao.getFruitCount();
			page.setTotalRecords(fruitCount);
			List<Fruit> fruits = fruitsDao.getFruitList(page);
			request.setAttribute("fruits", fruits);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	        // 获取请求参数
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
	                    // 验证用户是否为管理员
	                    boolean isAdmin = userService.validateUserAdminStatus(userId);
	                    request.setAttribute("isAdmin", isAdmin);
	                }
	            } catch (NumberFormatException e) {
	                // 处理参数转换错误
	                e.printStackTrace();
	            }
	        }

	        // 转发请求到 fruits_list.jsp
	        request.getRequestDispatcher("fruits_list.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
