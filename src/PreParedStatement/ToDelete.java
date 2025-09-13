package PreParedStatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class ToDelete {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String url="jdbc:postgresql://localhost:5432/jdbc";
		String username="postgres";
		String password="Shreyas@412";

		try {
			Class.forName("org.postgresql.Driver");
			
			Connection con = DriverManager.getConnection(url,username,password);
			
			String query = "delete from student where id=?";
			
			PreparedStatement pre = con.prepareStatement(query);
			
			pre.setInt(1, 2);
			
			pre.executeUpdate();
			
			con.close();
			
			System.out.println("delete");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
}
