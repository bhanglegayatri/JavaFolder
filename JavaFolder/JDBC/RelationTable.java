import java.sql.Connection;
import java.sql.SQLException;

public class RelationTable {

	private Connection con = null;

	public RelationTable() {
		super();
		try {
			con = JDBCConnnection.connection();
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}

	public void createRelation(int rollno,int id) {
		
	}
	
}
