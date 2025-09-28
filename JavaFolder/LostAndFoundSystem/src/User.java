import java.sql.Statement;
import java.sql.Connection;
import java.sql.ResultSet;

public class User {
    public static void viewFoundItems() {
        try(Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement()) {
            
            String query = "SELECT * FROM Found_Items";
            ResultSet rs = stmt.executeQuery(query);

            boolean hasData = false;

            while (rs.next()) {
                hasData = true;

                System.out.println("Id: "+rs.getInt("found_id"));
                System.out.println("Item: "+rs.getString("item_name"));
                System.out.println("Category: "+rs.getString("category"));
                System.out.println("Location: "+rs.getString("location"));
                System.out.println("Decription: "+rs.getString("description"));
                System.out.println("-------------------------------------: ");

            }
            if (!hasData) {
                System.out.println("No found items available");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
