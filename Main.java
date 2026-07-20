import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);           
        ExpenseManager manager = new ExpenseManager();

        while (true) {
            System.out.println("\n=== ExpenseMate ===");
            System.out.println("1. Add Expenses");
            System.out.println("2. View All Expenses");
            System.out.println("3. Show Monthly Total");
            System.out.println("4. Search Expenses");
            System.out.println("5. Exit");
            System.out.println("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();  //consume newline

            switch (choice) {
                case 1:

                System.out.println("Enter date (YYY-MM-DD): ");

                String date = sc.nextLine();
                System.out.println("Enter category: ");

                String cat = sc.nextLine();

                System.out.println("Enter amount: ");
                double amt = sc.nextDouble();

            
                

                Expense e = new Expense(date, cat, amt);
                manager.addExpense(e);                           
                break; 
                case 2:

                manager.viewAllExpenses();
                break;
                case 3:

                manager.showMonthlyTotal();
                break;
                case 4:

                System.out.println("Enter keyword to serach: ");
                String keyword = sc.nextLine();

                manager.searchExpenses(keyword);
                break;

                case 5:

                System.out.println("Exiting...Bye!");
                return;
                default:

                System.out.println("Invalid choice!");
            }
        } 
    }
}