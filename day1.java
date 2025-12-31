import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.x.protobuf.MysqlxResultset.FetchSuspendedOrBuilder;

public class day1 {

	public static void main(String[] args) {
		Connection con=null;
		Statement stmt=null;
		ResultSet res=null;
		int id,salary;
		String name,dept;
		try {
			 con=myConnect.connect();
			 stmt=con.createStatement();
			 res=stmt.executeQuery("select * from empolye");
			while(res.next()==true)
			{
				id = res.getInt(1);
				name = res.getString(2);
				dept = res.getString(3);
				salary = res.getInt(4);
				System.out.printf("%d  %-15s  %-10s  %d\n",id,name,dept,salary);
			}

		}
		catch (ClassNotFoundException |SQLException e)
		{
			e.printStackTrace();
		}
		
		finally
		{
			myConnect.close(res,stmt,con);
		}	
			
	}	
}
