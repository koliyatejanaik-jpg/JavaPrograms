import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class InsertAcceptingData {
	public static void main(String[]args)
	{
		Scanner sc1=new Scanner(System.in);
		Scanner sc2=new Scanner(System.in);
		int ID,Salary;
		String Name,Department;
		
		Connection con=null;
		PreparedStatement pstmt=null;
		String q="insert into empolye(empolyeID,empolyeName,empolyeDepartment,empolyeSalary)"
		 		+ " values (?,?,?,?)";
		
		System.out.println("Enter the ID");
		ID = sc1.nextInt();			
		System.out.println("Enter the Name");
		Name = sc2.nextLine();			
		System.out.println("Enter the Department");
		Department = sc2.nextLine();			
		System.out.println("Enter the Salary");
		Salary = sc1.nextInt();
		
		try 
		{
			con=myConnect.connect();
			pstmt=con.prepareStatement(q);			
			
			pstmt.setInt(1, ID);
			pstmt.setString(2, Name);
			pstmt.setInt(4, Salary);
			pstmt.setString(3, Department);
			
			int x = pstmt.executeUpdate();
			System.out.print("output is"+x);
			}
		catch (ClassNotFoundException | SQLException e)
		{
			
			e.getStackTrace();
		}
	}
}
