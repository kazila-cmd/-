package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.Page;

import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanListHandler;
import org.apache.commons.dbutils.handlers.ScalarHandler;

import com.oracle.wls.shaded.org.apache.bcel.generic.NEW;

import model.Fruit;
import utils.C3P0DataSourceUtils;



public class FruitsDao {
		//增
	public boolean insert(Fruit fruit) {
	    try (Connection conn = C3P0DataSourceUtils.getConnection()) {
	        QueryRunner qRunner = new QueryRunner();
	        String sql = "insert into fruits(name, price, intro, stock, cover) values(?,?,?,?,?)";
	        int num = qRunner.update(conn, sql, fruit.getName(), fruit.getPrice(), fruit.getIntro(), fruit.getStock(), fruit.getCover());
	        
	        if (num > 0) {
	            System.out.println("Inserted fruit: " + fruit.getName());
	            return true;
	        } else {
	            return false;
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	        return false;
	    }
	}

		//查
	public int getFruitCount() throws SQLException {
	    Connection conn = null;
	    try {
	        conn = C3P0DataSourceUtils.getConnection();
	        String sql = "select count(id) from fruits";
	        QueryRunner queryRunner = new QueryRunner();
	        long fruitCount = queryRunner.query(conn, sql, new ScalarHandler<Long>());
	        return (int) fruitCount;
	    } finally {
	        // 关闭 Connection
	        if (conn != null) {
	            try {
	                conn.close();
	            } catch (SQLException e) {
	                // 处理异常（这里可以记录日志或者进行其他处理）
	                e.printStackTrace();
	            }
	        }
	    }
	}

	public List<Fruit> getFruitList(Page page) throws SQLException {
	    int pageNumber = page.getCurrentPage();
	    int rowPerPage = page.getRowPerPage();
	    List<Fruit> fruitList = new ArrayList<>();
	    Connection conn = null;
	    try {
	        conn = C3P0DataSourceUtils.getConnection();
	        String sql = "select * from fruits limit ?,?";
	        QueryRunner queryRunner = new QueryRunner();
	        fruitList = queryRunner.query(conn, sql, new BeanListHandler<>(Fruit.class), (pageNumber - 1) * rowPerPage, rowPerPage);
	        return fruitList;
	    } finally {
	        // 关闭 Connection
	        if (conn != null) {
	            try {
	                conn.close();
	            } catch (SQLException e) {
	                // 处理异常（这里可以记录日志或者进行其他处理）
	                e.printStackTrace();
	            }
	        }
	    }
	}

	public boolean deleteFruitById(int fruitId) throws SQLException {
	    String sql = "DELETE FROM fruits WHERE id = ?";
	    Connection conn = null;
	    PreparedStatement ps = null;
	    try {
	        conn = C3P0DataSourceUtils.getConnection();
	        ps = conn.prepareStatement(sql);
	        ps.setInt(1, fruitId);
	        int affectedRows = ps.executeUpdate();
	        return affectedRows > 0;
	    } finally {
	        // 关闭 PreparedStatement
	        if (ps != null) {
	            try {
	                ps.close();
	            } catch (SQLException e) {
	                // 处理异常（这里可以记录日志或者进行其他处理）
	                e.printStackTrace();
	            }
	        }
	        // 关闭 Connection
	        if (conn != null) {
	            try {
	                conn.close();
	            } catch (SQLException e) {
	                // 处理异常（这里可以记录日志或者进行其他处理）
	                e.printStackTrace();
	            }
	        }
	    }
	}

		
		

}
