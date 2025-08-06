package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import utils.C3P0DataSourceUtils;

public class FruitService {

	public String getFruitName(int fruitId) {
	    String fruitName = null;
	    Connection connection = null;
	    PreparedStatement statement = null;
	    ResultSet resultSet = null;
	    try {
	        connection = C3P0DataSourceUtils.getConnection();
	        String query = "SELECT name FROM fruits WHERE id = ?";
	        statement = connection.prepareStatement(query);
	        statement.setInt(1, fruitId);
	        resultSet = statement.executeQuery();
	        if (resultSet.next()) {
	            fruitName = resultSet.getString("name");
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    } finally {
	        // 关闭 ResultSet
	        if (resultSet != null) {
	            try {
	                resultSet.close();
	            } catch (SQLException e) {
	                // 处理异常（这里可以记录日志或者进行其他处理）
	                e.printStackTrace();
	            }
	        }
	        // 关闭 PreparedStatement
	        if (statement != null) {
	            try {
	                statement.close();
	            } catch (SQLException e) {
	                // 处理异常（这里可以记录日志或者进行其他处理）
	                e.printStackTrace();
	            }
	        }
	        // 关闭 Connection
	        if (connection != null) {
	            try {
	                connection.close();
	            } catch (SQLException e) {
	                // 处理异常（这里可以记录日志或者进行其他处理）
	                e.printStackTrace();
	            }
	        }
	    }
	    return fruitName;
	}

	public double getFruitPrice(int fruitId) {
	    double fruitPrice = 0.0;
	    Connection connection = null;
	    PreparedStatement statement = null;
	    ResultSet resultSet = null;
	    try {
	        connection = C3P0DataSourceUtils.getConnection();
	        String query = "SELECT price FROM fruits WHERE id = ?";
	        statement = connection.prepareStatement(query);
	        statement.setInt(1, fruitId);
	        resultSet = statement.executeQuery();
	        if (resultSet.next()) {
	            fruitPrice = resultSet.getDouble("price");
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    } finally {
	        // 关闭 ResultSet
	        if (resultSet != null) {
	            try {
	                resultSet.close();
	            } catch (SQLException e) {
	                // 处理异常（这里可以记录日志或者进行其他处理）
	                e.printStackTrace();
	            }
	        }
	        // 关闭 PreparedStatement
	        if (statement != null) {
	            try {
	                statement.close();
	            } catch (SQLException e) {
	                // 处理异常（这里可以记录日志或者进行其他处理）
	                e.printStackTrace();
	            }
	        }
	        // 关闭 Connection
	        if (connection != null) {
	            try {
	                connection.close();
	            } catch (SQLException e) {
	                // 处理异常（这里可以记录日志或者进行其他处理）
	                e.printStackTrace();
	            }
	        }
	    }
	    return fruitPrice;
	}

}
