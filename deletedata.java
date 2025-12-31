import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.Scanner;

public class deletedata
{
	private static Statement stmt;
	private static PreparedStatement pstmt;

	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		String sql="delete from `empolye` where `empolyeId`=?";
		Connection con=null;
		
		try 
		{
			con=myConnect.connect();
			pstmt=con.prepareStatement(sql);
			System.out.println("Enter the employeeId to be deleted");
			int id=sc.nextInt();
			pstmt.setInt(1, id);
			System.out.println(pstmt.executeUpdate());
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		finally
		{
			
		}
	}

}
