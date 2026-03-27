import java.util.*;

public class GroupService {

    private List<User> users = new ArrayList<>();
    private Random random = new Random();

    public void createGroup(Scanner sc) {

        users.clear();

        int number;

        while (true) {
            System.out.print("Enter number of people in group: ");
            if (sc.hasNextInt()) {
                number = sc.nextInt();
                sc.nextLine();
                if (number > 0) break;
                else System.out.println("Number must be greater than 0.");
            } else {
                System.out.println("Invalid input!");
                sc.nextLine();
            }
        }

        for (int i = 1; i <= number; i++) {

            System.out.print("Enter name of person " + i + ": ");
            String name = sc.nextLine();

            int id = 1000 + random.nextInt(9000);

            User user = new User(id, name);
            users.add(user);

            System.out.println("Generated ID for " + name + " is: " + id);
        }

        System.out.println("Group created successfully!");
    }

    public void addExpense(Scanner sc) {

        if (users.isEmpty()) {
            System.out.println("Create group first!");
            return;
        }

        System.out.print("Enter ID of person who paid: ");
        int payerId = sc.nextInt();

        System.out.print("Enter total amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        User payer = null;

        for (User user : users) {
            if (user.getId() == payerId) {
                payer = user;
                break;
            }
        }

        if (payer == null) {
            System.out.println("Invalid ID!");
            return;
        }

        double splitAmount = amount / users.size();

        for (User user : users) {
            if (user.getId() != payerId) {
                user.addBalance(splitAmount);
            }
        }

        System.out.println("Each person owes: " + splitAmount);
    }

    public void searchUser(Scanner sc) {

        if (users.isEmpty()) {
            System.out.println("Create group first!");
            return;
        }

        System.out.print("Enter ID to search: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (User user : users) {
            if (user.getId() == id) {
                System.out.println("Name: " + user.getName());
                System.out.println("Pending Amount: " + user.getBalance());
                return;
            }
        }

        System.out.println("User not found!");
    }

    // -------- NEW FEATURE --------

    public void payPending(Scanner sc) {

        if (users.isEmpty()) {
            System.out.println("Create group first!");
            return;
        }

        System.out.print("Enter your ID: ");
        int id = sc.nextInt();

        User target = null;

        for (User user : users) {
            if (user.getId() == id) {
                target = user;
                break;
            }
        }

        if (target == null) {
            System.out.println("Invalid ID!");
            return;
        }

        if (target.getBalance() <= 0) {
            System.out.println("No pending amount.");
            return;
        }

        System.out.println("Your pending amount is: " + target.getBalance());
        System.out.print("Enter amount you want to pay now: ");
        double payAmount = sc.nextDouble();
        sc.nextLine();

        if (payAmount <= 0) {
            System.out.println("Invalid amount!");
            return;
        }

        if (payAmount > target.getBalance()) {
            System.out.println("You cannot pay more than pending amount.");
            return;
        }

        target.addBalance(-payAmount);

        System.out.println("Payment successful!");
        System.out.println("Remaining balance: " + target.getBalance());
    }
}