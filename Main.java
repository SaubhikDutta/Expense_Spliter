import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        GroupService groupService = new GroupService();

        int choice;

        while (true) {

            System.out.println("\n1. Create Group");
            System.out.println("2. Add Expense");
            System.out.println("3. Search User By ID");
            System.out.println("4. Pay Pending Amount");
            System.out.println("5. Exit");

            while (true) {
                System.out.print("Choose option: ");
                if (sc.hasNextInt()) {
                    choice = sc.nextInt();
                    sc.nextLine();
                    break;
                } else {
                    System.out.println("Invalid input!");
                    sc.nextLine();
                }
            }

            switch (choice) {

                case 1:
                    groupService.createGroup(sc);
                    break;

                case 2:
                    groupService.addExpense(sc);
                    break;

                case 3:
                    groupService.searchUser(sc);
                    break;

                case 4:
                    groupService.payPending(sc);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}