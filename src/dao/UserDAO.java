package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import connection.Dbconnection;
import model.User;

public class UserDAO {
	public boolean registerUser(User user) throws SQLException {
		Connection conn = Dbconnection.getConnection();
		
		String query = "insert into users(name, student_id, password, email, phone) values(?, ?, ?, ?, ?)";
		
		PreparedStatement ps = conn.prepareStatement(query);
		ps.setString(1, user.getName());
		ps.setString(2, user.getStudentId());
		ps.setString(3, user.getPassword());
		ps.setString(4, user.getEmail());
		ps.setString(5, user.getPhone());
		
		int rows = ps.executeUpdate();
		
		if(rows > 0) {
			return true;
		}
		return false;
	}
	
	public User loginUser(String studentId, String password) throws SQLException {
		Connection conn = Dbconnection.getConnection();
		
		String query = "select * from users where student_id = ? and password = ?";
		
		PreparedStatement ps = conn.prepareStatement(query);
		ps.setString(1, studentId);
		ps.setString(2, password);
		
		ResultSet rs = ps.executeQuery();
		if(rs.next()) {
			User user = new User();
			user.setId(rs.getInt("id"));
			user.setName(rs.getString("name"));
			user.setStudentId(rs.getString("student_id"));
			user.setPassword(rs.getString("password"));
			user.setEmail(rs.getString("email"));
			user.setPhone(rs.getString("phone"));
			
			return user;
		}
		return null;
	}
	
	public boolean updateUser(User user) throws SQLException {
		Connection conn = Dbconnection.getConnection();
		String query = "update users set name = ?, password = ?, email=?, phone=? where student_id=?";
		PreparedStatement ps = conn.prepareStatement(query);
		ps.setString(1, user.getName());
		ps.setString(2, user.getPassword());
		ps.setString(3, user.getEmail());
		ps.setString(4, user.getPhone());
		ps.setString(5, user.getStudentId());
		int rows = ps.executeUpdate();
		
		return rows > 0;
		
	}
	
	public boolean deleteUser(String studentId) {

	    try {

	        Connection con = Dbconnection.getConnection();

	        String query = "DELETE FROM users WHERE student_id=?";

	        PreparedStatement ps = con.prepareStatement(query);

	        ps.setString(1, studentId);

	        int rows = ps.executeUpdate();

	        return rows > 0;

	    } catch (SQLException e) {

	        e.printStackTrace();

	    }

	    return false;
	}
	
	public void getUserById(int id) {
		
	}

}
