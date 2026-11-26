import java.sql.*;
import java.util.Scanner;


public class delete_record {
		
	
		public static void main (String[] args ) {
			
			Scanner sc = new Scanner(System.in);
			
			try {	
				
				//load JDBC driver 
				Class.forName("com.mysql.jdbc.Driver");
				
				//register JDBC
				Connection con = DriverManager.getConnection(
						"jdbc:mysql://localhost:3306/college",
						"root",
						"snapfixai@12345"
						);
				
				System.out.println("Enter the Student ID to delete :- ");
				int id = sc.nextInt();
				
				
				String query ="DELETE FROM student WHERE id = ?";
				PreparedStatement ps = con.prepareStatement(query);
				ps.setInt(1, id);
				
				int rows = ps.executeUpdate();
				
				if(rows>0) {
					System.out.println("Record Delete Sucessfully !!");
				}
				else {
					System.out.println("Record not found !!");
				}
				
			}catch(Exception e) {
					System.out.println(e);
			}
			
		}
}	
