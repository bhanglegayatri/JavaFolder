import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Lost Items");
            System.out.println("2. Add Found Items");
            System.out.println("3. View Found Items");
            System.out.println("4. Exit");
            System.out.println("Enter Choice: ");
            
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    Admin.addLostItem();
                    break;
                case 2:
                    User.viewFoundItems();
                    break;
                case 3:
                    User.viewFoundItems();
                    break;
                case 4: 
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!!");
                    sc.next();
            }
        }
    }
}
