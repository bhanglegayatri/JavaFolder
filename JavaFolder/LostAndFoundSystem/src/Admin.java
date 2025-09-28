import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Admin {

    public static void addLostItem() {
        try (Connection conn = DBConnection.getConnection();
                Scanner sc = new Scanner(System.in)) {

            System.out.println("Enter Lost Item id: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.println("Enter User Id: ");
            int userId = Integer.parseInt(sc.nextLine());

            if (!isUserValid(conn, userId)) {
                System.out.println("User Id " + userId + " does not exist. Please enter a valid User Id.");
                return;
            }

            System.out.println("Enter Item name: ");
            String itemName = sc.nextLine();

            System.out.println("Enter Category: ");
            String category = sc.nextLine();

            System.out.println("Enter Location: ");
            String location = sc.nextLine();

            System.out.println("Enter Description: ");
            String desc = sc.nextLine(); // Description now properly captured

            // SQL query
            String query = "INSERT INTO LOST_ITEMS(lost_id, user_id, item_name, category, location, lost_date, description) "
                    +
                    "VALUES(?, ?, ?, ?, ?, SYSDATE, ?)";

            PreparedStatement stmt = conn.prepareStatement(query);

            stmt.setInt(1, id);
            stmt.setInt(2, userId);
            stmt.setString(3, itemName);
            stmt.setString(4, category);
            stmt.setString(5, location);
            stmt.setString(6, desc);

            int rowInserted = stmt.executeUpdate();
            System.out.println(rowInserted + " Lost Item Added");

        } catch (SQLException e) {
            e.printStackTrace();
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter valid integers for ID and User ID.");
        }
    }

    public static void addFoundItems() {
        try (Connection conn = DBConnection.getConnection();
            Scanner sc = new Scanner(System.in))
            {
                System.out.println("Enter Found Item Id: ");
                int id = Integer.parseInt(sc.nextLine());

                System.out.println("Enter item name: ");
                String itemName = sc.nextLine();

                System.out.println("Enter Category: ");
                String Category = sc.nextLine();

                System.out.println("Enter Location: ");
                String location = sc.nextLine();

                System.out.println("Enter Description: ");
                String desc = sc.nextLine();

                String query = "INSERT INTO FOUND_ITEMS (found_id, item_name, category, location, found_date, description)" 
                                + "VALUES (?, ?, ?, ?, SYSDATE, ?)";

                PreparedStatement stmt = conn.prepareStatement(query);
                stmt.setInt(1, id);
                stmt.setString(2, itemName);
                stmt.setString(3, Category);
                stmt.setString(4, location);
                stmt.setString(5, desc);

                int rowInserted = stmt.executeUpdate();
                System.out.println(rowInserted+" Found Item Added");
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        catch(NumberFormatException e){
            System.out.println("Please Enter valid numbers for ID and User ID.");
        }
    }

    private static boolean isUserValid(Connection conn, int userId) throws SQLException {
        String checkUserQuery = "SELECT COUNT(*) FROM USERS WHERE USER_ID = ?";
        try (PreparedStatement ps = conn.prepareStatement(checkUserQuery)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0; // ✅ Return true if user exists
                }
            }
        }
        return false;
    }
}
