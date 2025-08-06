package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import model.Fruit;
import model.User;
import utils.C3P0DataSourceUtils;


public class UsersDao {

	public UsersDao() {
	}
	 public boolean validateAdmin(String username, String password) {
	        return validateUserWithRole(username, password, 1); // 1 表示管理员
	    }

	    // 验证普通用户身份
	    public boolean validateUser(String username, String password) {
	        return validateUserWithRole(username, password, 0); // 0 表示普通用户
	    }

	    // 通用的验证方法，根据角色验证用户身份
	    private boolean validateUserWithRole(String username, String password, int isAdmin) {
	        Connection conn = null;
	        PreparedStatement stmt = null;
	        ResultSet rs = null;
	        try {
	            conn = C3P0DataSourceUtils.getConnection();
	            String sql = "SELECT * FROM users WHERE username = ? AND password = ? AND isadmin = ?";
	            stmt = conn.prepareStatement(sql);
	            stmt.setString(1, username);
	            stmt.setString(2, password);
	            stmt.setInt(3, isAdmin);
	            rs = stmt.executeQuery();
	            return rs.next(); // 如果查询结果有记录，则表示验证成功
	        } catch (SQLException e) {
	            e.printStackTrace();
	        } finally {
	            closeResources(conn, stmt, rs);
	        }
	        return false;
	    }

	    // 关闭资源的方法
	    private void closeResources(Connection conn, PreparedStatement stmt, ResultSet rs) {
	        try {
	            if (rs != null) rs.close();
	            if (stmt != null) stmt.close();
	            if (conn != null) conn.close();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
	public boolean addUser(int accountId, String username, String password, boolean isAdmin) {
        Connection conn = null;
        PreparedStatement stmt = null;
        try {
            conn = C3P0DataSourceUtils.getConnection();
            String sql = "INSERT INTO users (id, username, password, isadmin) VALUES (?, ?, ?, ?)";
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, accountId);
            stmt.setString(2, username);
            stmt.setString(3, password);
            stmt.setBoolean(4, isAdmin);
            int rowsInserted = stmt.executeUpdate();
            return rowsInserted > 0;  // 如果插入成功则返回true，否则返回false
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            // 关闭资源
            try {
                if (stmt != null) {
                    stmt.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
	}
	public User getUserByUsername(String username) throws SQLException {
	    Connection conn = null;
	    try {
	        conn = C3P0DataSourceUtils.getConnection();
	        QueryRunner runner = new QueryRunner();
	        String sql = "SELECT * FROM users WHERE username = ?";
	        User user = runner.query(conn, sql, new BeanHandler<>(User.class), username);
	        return user;
	    } finally {
	        if (conn != null) {
	            conn.close();
	        }
	    }
	}

	public List<User> getUserList() {
		Connection conn=null;
		List<User> usersList = new ArrayList<>();
		try {
			conn = C3P0DataSourceUtils.getConnection();
			String sql="select * from users";
			QueryRunner queryRunner = new QueryRunner();
			usersList = queryRunner.query(conn, sql, new BeanListHandler<>(User.class));

			return usersList;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
			if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
		}
		return null;
	}	
	public boolean deleteUserById(int userId) throws SQLException {
	    String sql = "DELETE FROM users WHERE id = ?";
	    Connection conn = null;
	    PreparedStatement ps = null;
	    boolean deleted = false;

	    try {
	        conn = C3P0DataSourceUtils.getConnection();
	        ps = conn.prepareStatement(sql);
	        ps.setInt(1, userId);
	        int affectedRows = ps.executeUpdate();
	        deleted = affectedRows > 0;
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

	    return deleted;
	}

	public boolean updateUser(String username, String password, int id) throws SQLException {
	    Connection conn = null;
	    try {
	        conn = C3P0DataSourceUtils.getConnection();
	        String sql = "UPDATE users SET username = ?, password = ? WHERE id = ?";
	        QueryRunner qRunner = new QueryRunner();
	        int rowsAffected = qRunner.update(conn, sql, username, password, id);
	        return rowsAffected > 0;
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

	public User getUserById(int id) throws SQLException {
	    Connection conn = null;
	    try {
	        conn = C3P0DataSourceUtils.getConnection();
	        String sql = "SELECT * FROM users WHERE id = ?";
	        QueryRunner qRunner = new QueryRunner();
	        User user = qRunner.query(conn, sql, new BeanHandler<>(User.class), id);
	        return user;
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

	private Connection connection;
	public void close() {
        try {
            if (connection != null) {
                connection.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}