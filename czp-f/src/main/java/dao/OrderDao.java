package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import model.Fruit;
import model.Order;
import model.User;
import utils.C3P0DataSourceUtils;

public class OrderDao {
	public boolean insert(Order order) {
	    Connection conn = null;
	    PreparedStatement pstmt = null;

	    try {
	        conn = C3P0DataSourceUtils.getConnection();

	        // Check if the order already exists for the same user and fruit
	        String checkSql = "SELECT * FROM orders WHERE userid = ? AND fruit_name = ?";
	        pstmt = conn.prepareStatement(checkSql);
	        pstmt.setInt(1, order.getUserId());
	        pstmt.setString(2, order.getFruitName());
	        ResultSet rs = pstmt.executeQuery();

	        if (rs.next()) {
	            // If the order already exists, update quantity and fruit_price
	            int existingQuantity = rs.getInt("quantity");
	            double existingFruitPrice = rs.getDouble("fruit_price");

	            int newQuantity = existingQuantity + order.getQuantity();
	            double newFruitPrice = existingFruitPrice + (order.getQuantity() * order.getTotalAmount());

	            String updateSql = "UPDATE orders SET quantity = ?, fruit_price = ? WHERE userid = ? AND fruit_name = ?";
	            pstmt = conn.prepareStatement(updateSql);
	            pstmt.setInt(1, newQuantity);
	            pstmt.setDouble(2, newFruitPrice);
	            pstmt.setInt(3, order.getUserId());
	            pstmt.setString(4, order.getFruitName());
	            pstmt.executeUpdate();
	        } else {
	            // If the order does not exist, insert a new record
	            String insertSql = "INSERT INTO orders (userid, username, fruit_name, quantity, fruit_price) VALUES (?, ?, ?, ?, ?)";
	            pstmt = conn.prepareStatement(insertSql);
	            pstmt.setInt(1, order.getUserId());
	            pstmt.setString(2, order.getUserName());
	            pstmt.setString(3, order.getFruitName());
	            pstmt.setInt(4, order.getQuantity());
	            pstmt.setDouble(5, order.getQuantity() * order.getTotalAmount());
	            pstmt.executeUpdate();
	        }

	        return true;

	    } catch (SQLException e) {
	        e.printStackTrace(); // Consider logging the exception instead
	    } finally {
	        // Close resources
	        try {
	            if (pstmt != null) {
	                pstmt.close();
	            }
	            if (conn != null) {
	                conn.close();
	            }
	        } catch (SQLException e) {
	            e.printStackTrace(); // Consider logging the exception instead
	        }
	    }

	    return false;
	}


	
	public List<Order> getOrderList() {
	    Connection conn = null;
	    PreparedStatement stmt = null;
	    ResultSet rs = null;
	    List<Order> orderList = new ArrayList<>();

	    try {
	        conn = C3P0DataSourceUtils.getConnection();
	        String sql = "SELECT * FROM orders";
	        stmt = conn.prepareStatement(sql);
	        rs = stmt.executeQuery();

	        while (rs.next()) {
	            // Create a new Order object for each row in the ResultSet
	            Order order = new Order();
	            // Assuming Order class has setters for its properties
	            order.setUserName(rs.getString("username"));
	            order.setUserId(rs.getInt("userid"));
	            order.setQuantity(rs.getInt("quantity"));
	            order.setFruitName(rs.getString("fruit_name"));
	            order.setTotalAmount(rs.getFloat("fruit_price"));
	            // Set other properties accordingly

	            // Add the Order object to the list
	            orderList.add(order);
	        }

	        return orderList;
	    } catch (SQLException e) {
	        e.printStackTrace();
	    } finally {
	        // Close ResultSet, PreparedStatement and Connection
	        try {
	            if (rs != null) rs.close();
	            if (stmt != null) stmt.close();
	            if (conn != null) conn.close();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    return null;
	}
	public List<Order> getOrderListByUserId(int userId) {
	    Connection conn = null;
	    PreparedStatement stmt = null;
	    ResultSet rs = null;
	    List<Order> orderList = new ArrayList<>();

	    try {
	        conn = C3P0DataSourceUtils.getConnection();
	        String sql = "SELECT * FROM orders WHERE userid = ?";
	        stmt = conn.prepareStatement(sql);
	        stmt.setInt(1, userId);
	        rs = stmt.executeQuery();

	        while (rs.next()) {
	            // Create a new Order object for each row in the ResultSet
	            Order order = new Order();
	            // Assuming Order class has setters for its properties
	            order.setUserName(rs.getString("username"));
	            order.setUserId(rs.getInt("userid"));
	            order.setQuantity(rs.getInt("quantity"));
	            order.setFruitName(rs.getString("fruit_name"));
	            order.setTotalAmount(rs.getFloat("fruit_price"));
	            // Set other properties accordingly

	            // Add the Order object to the list
	            orderList.add(order);
	        }

	        return orderList;
	    } catch (SQLException e) {
	        e.printStackTrace();
	    } finally {
	        // Close ResultSet, PreparedStatement and Connection
	        try {
	            if (rs != null) rs.close();
	            if (stmt != null) stmt.close();
	            if (conn != null) conn.close();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    return null;
	}

	 
}
