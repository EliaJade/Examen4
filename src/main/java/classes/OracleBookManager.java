package classes;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class OracleBookManager {
	 private Connection conn;

	    public OracleBookManager() throws SQLException, ClassNotFoundException {
	        Class.forName("oracle.jdbc.driver.OracleDriver");
	        conn = DriverManager.getConnection(
	                "jdbc:oracle:thin:@localhost:1521:XE", "username", "password");
	    }

	    public void insertBook(Book book) throws SQLException {
	        String sql = "INSERT INTO BOOKS(ISBN, TITLE, AUTHOR, PRICE) VALUES (?, ?, ?, ?)";
	        PreparedStatement ps = conn.prepareStatement(sql);
	        ps.setString(1, book.getIsbn());
	        ps.setString(2, book.getTitle());
	        ps.setString(3, book.getAuthor());
	        ps.setDouble(4, book.getPrice());
	        ps.executeUpdate();
	    }

	    public void queryBooksByAuthor(String author) throws SQLException {
	        String sql = "SELECT * FROM BOOKS WHERE AUTHOR = ?";
	        PreparedStatement ps = conn.prepareStatement(sql);
	        ps.setString(1, author);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	            System.out.println(rs.getString("TITLE") + " - " + rs.getDouble("PRICE"));
	        }
	    }

	    public void close() throws SQLException {
	        if (conn != null) conn.close();
	    }
	}
	
