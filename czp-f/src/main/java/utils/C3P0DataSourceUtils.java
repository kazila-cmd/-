package utils;
import java.beans.PropertyVetoException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.sql.DataSource;

import com.mchange.v2.c3p0.ComboPooledDataSource;

public class C3P0DataSourceUtils {

    private static ComboPooledDataSource ds;

    static {
        ds = new ComboPooledDataSource();
        //try {
           // ds.setDriverClass("com.mysql.cj.jdbc.Driver");
           // ds.setJdbcUrl("jdbc:mysql://localhost:3306/jdbc?serverTimezone=GMT%2B8");
           // ds.setUser("root");
           // ds.setPassword("123456");
           // ds.setMaxPoolSize(15);
            //ds.setMinPoolSize(10);
            //ds.setInitialPoolSize(10);
        //} catch (PropertyVetoException e) {
           // e.printStackTrace();
        //}
    }

    public static DataSource getDataSource() {
        return ds;
    }

    public static Connection getConnection() {
        try {
            return ds.getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

	
}
