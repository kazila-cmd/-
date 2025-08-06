package service;

import java.sql.SQLException;

import dao.UsersDao;
import model.User;

public class UserService {
	UsersDao usersDao=new UsersDao();
	public UserService() {
		
	}
	public User LoginServlet(int userId, String password) {
        try {
            User user = usersDao.getUserById(userId);
            if (user != null && user.getPassword().equals(password)) {
                return user;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
	public User updateService(String username, String password, int id) {
	    try {
	        boolean success = usersDao.updateUser(username, password, id);
	        if (success) {
	            return usersDao.getUserById(id); // 假设有一个方法可以通过 ID 获取用户对象
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return null;
	}
	public boolean validateUserAdminStatus(int userId) {
        try {
            User user = usersDao.getUserById(userId);
            return user != null && user.isIsadmin();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
	public User IDServlet(int userId) {
        try {
            User user = usersDao.getUserById(userId);
            if (user != null ) {
                return user;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
	 public void close() {
	        usersDao.close(); 
	    }
}
