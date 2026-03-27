import java.sql.*;
import java.util.Scanner;

public class UserService {

    private Scanner sc;

    public UserService(Scanner sc) {
        this.sc = sc;
    }

    public void searchUserById() {

        try {

            System.out.print("Enter User ID to search: ");
            int id = sc.nextInt();

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM users WHERE id = ?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("User Found → Name: " + rs.getString("name"));
            } else {
                System.out.println("User Not Found.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}