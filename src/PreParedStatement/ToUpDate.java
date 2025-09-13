package PreParedStatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ToUpDate {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url="jdbc:postgresql://localhost:5432/jdbc";
		String username="postgres";
		String password="Shreyas@412";

		try {
			Class.forName("org.postgresql.Driver");
			
			Connection con = DriverManager.getConnection(url, username, password);
			
			String query = "update student set mark = ? where id = ?";
			
	        PreparedStatement pre = con.prepareStatement(query);
	        
	        pre.setInt(1, 87);
	        pre.setInt(2, 2);
			
			pre.executeUpdate();
			
			con.close();
			
			System.out.println("updated");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
