package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;

import model.Cart;
import model.User;
import utils.C3P0DataSourceUtils;

public class CartDao {

	public void addToCart(int userId, int fruitId, int quantity, String fruitName, double fruitPrice) {
	    Connection conn = null;
	    PreparedStatement pstmt = null;
	    ResultSet rs = null;

	    try {
	        conn = C3P0DataSourceUtils.getConnection();

	        // 先检查购物车中是否已经存在相同的水果
	        String checkSql = "SELECT * FROM cart WHERE user_id = ? AND fruit_id = ?";
	        pstmt = conn.prepareStatement(checkSql);
	        pstmt.setInt(1, userId);
	        pstmt.setInt(2, fruitId);
	        rs = pstmt.executeQuery();

	        if (rs.next()) {
	            // 如果存在相同的水果，更新数量和价格
	            int existingQuantity = rs.getInt("quantity");
	            double existingPrice = rs.getDouble("fruit_price");

	            int newQuantity = existingQuantity + quantity;
	            double newPrice = existingPrice + (quantity * fruitPrice);

	            String updateSql = "UPDATE cart SET quantity = ?, fruit_price = ? WHERE user_id = ? AND fruit_id = ?";
	            pstmt = conn.prepareStatement(updateSql);
	            pstmt.setInt(1, newQuantity);
	            pstmt.setDouble(2, newPrice);
	            pstmt.setInt(3, userId);
	            pstmt.setInt(4, fruitId);
	            pstmt.executeUpdate();
	        } else {
	            // 如果购物车中没有相同的水果，插入新记录
	            String insertSql = "INSERT INTO cart (user_id, fruit_id, quantity, fruit_name, fruit_price) VALUES (?, ?, ?, ?, ?)";
	            pstmt = conn.prepareStatement(insertSql);
	            pstmt.setInt(1, userId);
	            pstmt.setInt(2, fruitId);
	            pstmt.setInt(3, quantity);
	            pstmt.setString(4, fruitName);
	            pstmt.setDouble(5, quantity * fruitPrice); // 计算总价格
	            pstmt.executeUpdate();
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    } finally {
	        // 关闭资源
	        try {
	            if (rs != null) {
	                rs.close();
	            }
	            if (pstmt != null) {
	                pstmt.close();
	            }
	            if (conn != null) {
	                conn.close();
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
	}


	public List<Cart> getCartItems(int userId) {
	    List<Cart> cartItems = new ArrayList<>();
	    Connection connection = null;
	    PreparedStatement statement = null;
	    ResultSet resultSet = null;

	    try {
	        connection = C3P0DataSourceUtils.getConnection();
	        String query = "SELECT cart_id, user_id, fruit_id, quantity, fruit_name, fruit_price FROM cart WHERE user_id = ?";
	        statement = connection.prepareStatement(query);
	        statement.setInt(1, userId);
	        resultSet = statement.executeQuery();

	        while (resultSet.next()) {
	            int cartId = resultSet.getInt("cart_id");
	            int fruitId = resultSet.getInt("fruit_id");
	            int quantity = resultSet.getInt("quantity");
	            String fruitName = resultSet.getString("fruit_name");
	            float fruitPrice = resultSet.getFloat("fruit_price");

	            Cart cartItem = new Cart(cartId, userId, fruitId, quantity, fruitName, fruitPrice);
	            cartItems.add(cartItem);

	            // Debug output
	            System.out.println("Fetched cart item: " + cartItem);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    } finally {
	        // 关闭资源
	        try {
	            if (resultSet != null) {
	                resultSet.close();
	            }
	            if (statement != null) {
	                statement.close();
	            }
	            if (connection != null) {
	                connection.close();
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
	    return cartItems;
	}

    public Cart getCartItemById(int id) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        Cart cart = null;
        
        try {
            conn = C3P0DataSourceUtils.getConnection();
            String sql = "SELECT * FROM cart WHERE cart_id = ?";
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            rs = stmt.executeQuery();
            
            if (rs.next()) {
                cart = new Cart();
                cart.setCartId(rs.getInt("cart_id"));
                cart.setFruitName(rs.getString("fruit_name")); // 注意这里使用数据库中的字段名
                cart.setQuantity(rs.getInt("quantity"));
                cart.setFruitPrice(rs.getFloat("fruit_price"));
                
                // 可以在这里添加其他可能为空的属性的处理逻辑
                if (cart.getFruitName() == null) {
                    cart.setFruitName("Unknown Fruit");
                }
            }
            
        } finally {
            // 关闭 ResultSet、PreparedStatement 和 Connection
            if (rs != null) {
                rs.close();
            }
            if (stmt != null) {
                stmt.close();
            }
            if (conn != null) {
                conn.close();
            }
        }
        
        return cart;
    }

    public boolean clearCart(int userId) throws SQLException {
        String sql = "DELETE FROM Cart WHERE userId = ?";
        
        try (Connection conn = C3P0DataSourceUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, userId);
            int affectedRows = ps.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            e.printStackTrace(); // 可以根据需要处理异常
            throw e; // 可以选择抛出异常供上层处理
        }
    }
}
