import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class myConnect {
	private static String url="jdbc:mysql://localhost:3306/jdbc.nov2025";
	private static String username="root";
	private  static String password="T6304@teja";
	
	static Connection con=null;
	static Connection connect()throws ClassNotFoundException,SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		con=DriverManager.getConnection(url,username,password);
		return con;
	}
	static void close(ResultSet res,Statement stmt,Connection con)
	{
		try {
			if(res!=null)
				res.close();
			if(res!=null)	
				stmt.close();
			if(res!=null)
				con.close();
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
			
	}
}
