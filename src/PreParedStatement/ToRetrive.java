package PreParedStatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ToRetrive {
public static void main(String[] args) {
		
		String url="jdbc:postgresql://localhost:5432/jdbc";
		String username="postgres";
		String password="Shreyas@412";
		
		try {
			Class.forName("org.postgresql.Driver");
		
			Connection con = DriverManager.getConnection(url, username, password);
			
			String query = "select mark from student where id=?";
			
			PreparedStatement pre = con.prepareStatement(query);
			
			pre.setInt(1, 2);
			
			ResultSet res = pre.executeQuery();
			
			if(res.next()) {
				int marks = res.getInt("mark");
				System.out.println(" mark " + marks);
			}
			else {
				System.out.println("data not found");
			}
			con.close();
			
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
	
	
}
