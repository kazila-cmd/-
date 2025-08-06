package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Message;
import utils.C3P0DataSourceUtils;

public class MessageDao {
	public boolean insertMessage(Message message) {
        Connection conn = null;
        try {
            conn = C3P0DataSourceUtils.getConnection();

            String sql = "INSERT INTO message (user_id, username, message_content) VALUES (?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, message.getUserId());
            stmt.setString(2, message.getUsername());
            stmt.setString(3, message.getMessageContent());

            int num = stmt.executeUpdate();
            if (num > 0) {
                System.out.println("Message inserted successfully.");
                return true;
            }
            return false;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
	
	public List<Message> getMessageList() {
	    List<Message> messageList = new ArrayList<>();
	    Connection conn = null;
	    PreparedStatement stmt = null;
	    ResultSet rs = null;

	    try {
	        conn = C3P0DataSourceUtils.getConnection();
	        stmt = conn.prepareStatement("SELECT user_id, username, message_content FROM message");
	        rs = stmt.executeQuery();

	        while (rs.next()) {
	            Message message = new Message();
	            message.setUserId(rs.getInt("user_id"));
	            message.setUsername(rs.getString("username"));
	            message.setMessageContent(rs.getString("message_content"));
	            // Set other properties accordingly

	            messageList.add(message);
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	        // Handle or log the exception as needed
	    } finally {
	        try {
	            if (rs != null) {
	                rs.close();
	            }
	            if (stmt != null) {
	                stmt.close();
	            }
	            if (conn != null) {
	                conn.close();
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	            // Handle or log the exception as needed
	        }
	    }

	    return messageList;
	}


}
