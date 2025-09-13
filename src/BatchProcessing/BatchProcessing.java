package BatchProcessing;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class BatchProcessing {

	public static void main(String[] args) {
		
		try {
			Class.forName("org.postgresql.Driver");
			
			Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/jdbc?user=postgres&password=Shreyas@412");
			
			String sql="insert into student values(?,?,?)";
			
			PreparedStatement pst = con.prepareStatement(sql);
			
			pst.setInt(1, 11);
			pst.setString(2, "ashok");
			pst.setInt(3, 87);
			pst.addBatch();
			
			pst.setInt(1, 12);
			pst.setString(2, "prathmesh");
			pst.setInt(3, 90);
			pst.addBatch();
			
			pst.setInt(1, 13);
			pst.setString(2,"aadi");
			pst.setInt(3, 69);
			pst.addBatch();
			
			pst.executeBatch();
			
			con.close();
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
}
