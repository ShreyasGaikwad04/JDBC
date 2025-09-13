package ToInserTheData;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class insert {

	public static void main(String[] args) {
	
		String url="jdbc:postgresql://localhost:5432/jdbc";
		String username="postgres";
		String password="Shreyas@412";
		
		
		try {
			
			Class.forName("org.postgresql.Driver");
			
			Connection con = DriverManager.getConnection(url, username, password);
			
			String query = "insert into student values(2,'ashok', 99)";
			
			Statement stm = con.createStatement();
			
			stm.executeUpdate(query);
			
			con.close();
			
			System.out.println("data insertd");
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	
	}
}
