import java.sql.*;
import java.util.Scanner;

public class ExpenseService {

    private Scanner sc;

    public ExpenseService(Scanner sc) {
        this.sc = sc;
    }

    public void addExpense() {

        try {

            System.out.print("Enter Group ID: ");
            int groupId = sc.nextInt();

            System.out.print("Enter amount: ");
            double amount = sc.nextDouble();

            System.out.print("Enter paid by user ID: ");
            int paidBy = sc.nextInt();

            System.out.print("Enter number of members splitting: ");
            int count = sc.nextInt();

            double splitAmount = amount / count;

            Connection con = DBConnection.getConnection();

            String expenseQuery =
                    "INSERT INTO expenses (group_id, amount, paid_by) VALUES (?, ?, ?)";

            PreparedStatement ps =
                    con.prepareStatement(expenseQuery, Statement.RETURN_GENERATED_KEYS);

            ps.setInt(1, groupId);
            ps.setDouble(2, amount);
            ps.setInt(3, paidBy);
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            rs.next();
            int expenseId = rs.getInt(1);

            System.out.println("Each person should pay: " + splitAmount);

            for (int i = 0; i < count; i++) {

                System.out.print("Enter user ID: ");
                int userId = sc.nextInt();

                if (userId != paidBy) {

                    String splitQuery =
                            "INSERT INTO splits (expense_id, user_id, amount_owed) VALUES (?, ?, ?)";

                    PreparedStatement splitPs =
                            con.prepareStatement(splitQuery);

                    splitPs.setInt(1, expenseId);
                    splitPs.setInt(2, userId);
                    splitPs.setDouble(3, splitAmount);
                    splitPs.executeUpdate();

                    System.out.println("User " + userId + " owes " + splitAmount);
                }
            }

            System.out.println("Expense Added Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}