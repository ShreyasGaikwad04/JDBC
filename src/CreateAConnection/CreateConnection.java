package CreateAConnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class CreateConnection {

	public static void main(String[] args) {
		
		String url="jdbc:postgresql://localhost:5432/jdbc";
		String username="postgres";
		String password="Shreyas@412";
		
		try {
			Class.forName("org.postgresql.Driver");

			 try {
				Connection con = DriverManager.getConnection(url, username, password);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
