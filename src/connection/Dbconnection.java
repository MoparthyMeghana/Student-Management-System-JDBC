package connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Dbconnection {
//	Class.forName("com.mysql.cj.jdbc.driver");
	private static final String url = "jdbc:mysql://localhost:3306/usermanagement";
	private static final String username = "root";
	private static final String password = "root";
	public static Connection getConnection() throws SQLException {
		Connection conn = DriverManager.getConnection(url, username, password);
		System.out.println("Database Connected Successfully");
		return conn;
	}
}
