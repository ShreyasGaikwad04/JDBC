package ToRetriveTheData;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Retrive {

	public static void main(String[] args) {
		
		String url="jdbc:postgresql://localhost:5432/jdbc";
		String username="postgres";
		String password="Shreyas@412";
		
		try {
			Class.forName("org.postgresql.Driver");
		
			Connection con = DriverManager.getConnection(url, username, password);
			
			Statement stm = con.createStatement();
			
			String query = "select * from student";
			
			ResultSet res = stm.executeQuery(query);
			
			while(res.next()) {
				int id = res.getInt("id");
				String name = res.getString("name");
				int marks = res.getInt("mark");
				System.out.println("id "+ id + " name "+ name + " mark " + marks);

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
