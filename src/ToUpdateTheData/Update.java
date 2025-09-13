package ToUpdateTheData;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Update {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String url="jdbc:postgresql://localhost:5432/jdbc";
		String username="postgres";
		String password="Shreyas@412";

		try {
			Class.forName("org.postgresql.Driver");
			
			Connection con = DriverManager.getConnection(url, username, password);
			
			String query = "update student set mark = 90 where id = 2";
			
			Statement stm = con.createStatement();
			
			stm.executeUpdate(query);
			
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
