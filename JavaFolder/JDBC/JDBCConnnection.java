import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JDBCConnnection {
	
	public static Connection connection() throws ClassNotFoundException, SQLException {
		Class.forName("org.postgresql.Driver");
		return DriverManager.getConnection("jdbc:postgresql://dpg-cv3ca256l47c73fc3k10-a.oregon-postgres.render.com/student_teacher_gjgl","root","fiJGllnGPpqul8rg2TC4RCvWRLONUbT5");
	}
	
}	
