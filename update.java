import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;
public class update
{
	private static Connection con;
	private static PreparedStatement pstmt;
	
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		String url = "jdbc:mysql://localhost:3306/jdbc.nov2025";
		String username="root";
		String password="T6304@teja";
		
		System.out.println("Enter the department");
		String dept=sc.next();
		System.out.println("Enter salary to be incremented");
		int inc=sc.nextInt();

		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection(url,username,password);
			String sql="update `empolye` set `empolyeSalary`=`empolyeSalary`+? where `empolyeDepartment`=?";
			pstmt=con.prepareStatement(sql);
			pstmt.setInt(1, inc);
			pstmt.setString(2,dept);
			System.out.println(pstmt.executeUpdate());
			
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		finally
		{
			myConnect.close(null, pstmt, con);
		}
			
		

	}
}
