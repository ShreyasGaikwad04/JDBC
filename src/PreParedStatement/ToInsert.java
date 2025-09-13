package PreParedStatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class ToInsert {
	
	public static void main(String[] args) {
		
		String url="jdbc:postgresql://localhost:5432/jdbc";
		String username="postgres";
		String password="Shreyas@412";
		
		
		try {
			
			Class.forName("org.postgresql.Driver");
			
			Connection con = DriverManager.getConnection(url, username, password);
			
			String query = "insert into student values(?,?,?)";
		
			PreparedStatement pre = con.prepareStatement(query);
			
			pre.setInt(1, 2);
			pre.setString(2, "ashok");
			pre.setInt(3, 36);

			pre.execute();
			
			con.close();
			
			System.out.println("data insertd");
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	
	}

}
