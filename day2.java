import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;
public class day2 {

	public static void main(String[] args) {
		Connection con=null;
		Statement stmt=null;
		 String q="insert into empolye(empolyeID,empolyeName,empolyeDepartment,empolyeSalary)"
		 		+ " values (6,'k.pavani','finance',30000)"; 
		try {
		con = myConnect.connect();
		 stmt = con.createStatement();
		 int x = stmt.executeUpdate(q);
		 System.out.println("output is "+x);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		finally
		{
			myConnect.close(null, stmt, con);
		}
	}

}
