import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StudentService {

	private Connection con = null;

	public StudentService() {
		super();
		try {
			con = JDBCConnnection.connection();
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}

	public void add() {
		 String name;
		 String division;
		 float marks;
		 int id;
		 
		 Scanner sc = new Scanner(System.in);
		 
		 System.out.println("Enter Teacher ID : ");
		 id = sc.nextInt();
		 try {
			ResultSet rs = con.createStatement().executeQuery("Select * from Teacher where id = "+id);
			if(!rs.next()) {
				System.out.println("INVALID TEACHER ID !! ");
				return;
			}
			System.out.println("Enter Student Details : ");
			System.out.println("Name : ");
			name = sc.next();
			System.out.println("Division : ");
			division =sc.next();
			System.out.println("Marks : ");
			marks = sc.nextFloat();
			PreparedStatement psmt = con.prepareStatement("Insert into "
					+ "Student(name,division,marks)"
					+ " values(?,?,?)");
			psmt.setString(1, name);
			psmt.setString(2, division);
			psmt.setFloat(3, marks);
			psmt.executeUpdate();
			
			Statement smt = con.createStatement();
			rs  = smt.executeQuery("Select * from Student order by rollno desc");
			rs.next();
			int rollno = rs.getInt(1);
			psmt = con.prepareStatement("Insert into student_teacher values(?,?)");
			psmt.setInt(1, rollno);
			psmt.setInt(2, id);
			psmt.executeUpdate();
			
		 } catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		 
	}
	
	public List<Student> display(){
		List<Student> s = new ArrayList<Student>();
		try {
			ResultSet rs = con.createStatement().executeQuery("Select * from Student");
			while(rs.next()) {
				s.add(new Student(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getFloat(4)));
			}		
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return s;
	}

}
