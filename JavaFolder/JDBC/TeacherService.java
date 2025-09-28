import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TeacherService {
	
	private Connection con = null;
	
	public TeacherService() {
		super();
		try {
			con = JDBCConnnection.connection();
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}

	public void add() {
		 String name;
		 String subject;
		 String department;
		 float exp;
		 float salary;
		 
		 Scanner sc = new Scanner(System.in);
		 
		 System.out.println("Enter Teacher Details : ");
		 System.out.println("Name : ");
		 name =sc.next();
		 System.out.println("Subject : ");
		 subject =sc.next();
		 System.out.println("Department : ");
		 department = sc.next();
		 System.out.println("EXP : ");
		 exp = sc.nextFloat();
		 System.out.println("Salary : ");
		 salary = sc.nextFloat();
		 
		 try {
			PreparedStatement psmt = con.prepareStatement("Insert into "
			 		+ "teacher(name,subject,department,exp,salary) "
			 		+ "values(?,?,?,?,?)");
			psmt.setString(1, name);
			psmt.setString(2, subject);
			psmt.setString(3, department);
			psmt.setFloat(4, exp);
			psmt.setFloat(5, salary);
			psmt.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		 
		 
	}
	
	public List<Teacher> display(){
		List<Teacher> t = new ArrayList<>();
		try {
			ResultSet rs = con.createStatement().executeQuery("Select * from Teacher");
			while(rs.next()) {
				t.add(new Teacher(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getFloat(5),rs.getFloat(6)));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return t;
	}
	
	
	
}
