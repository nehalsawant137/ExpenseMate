import java.io.*;
import java.util.*;

public class ExpenseManager {
    private List<Expense> expenses = new ArrayList<>();
    private final String fileName = "expenses.csv";

    public ExpenseManager(){
        loadExpenses();
    }

    public void addExpense(Expense exp){

        expenses.add(exp);
        saveExpenseToFile(exp);       
    }

    public void viewAllExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses found.");
        }else {
            for (Expense e : expenses) {
                e.display();
            }
        }
    }

    public void searchExpenses(String keyword) {
        boolean found = false;
        for (Expense e : expenses) {
            if (e.getCategory().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println("Date: " + e.getDate() + ", Category: " + e.getCategory() + ", Amount: " + e.getAmount());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No matching expenses found.");
        }
    }

    public void showMonthlyTotal() {
        double total = 0;
        for (Expense e : expenses) {
            total += e.getAmount();
        }
        System.out.println("Total Expenses: $" + total);
    }

    public void showDate(String searchDate){
        boolean found = false;
        for (Expense e : expenses) {
            if (e.getDate().equals(searchDate)){
                e.display();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No expenses found foe date: " + searchDate);
        }
    }
    
    public void showCategory(String searchCategory) {
        boolean found = false;
        for (Expense e : expenses) {
            if (e.getCategory().equalsIgnoreCase(searchCategory)) {
                e.display();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No expenses found for category: " + searchCategory);
        }
    }

    private void saveExpenseToFile(Expense e) {
        try (FileWriter fw = new FileWriter(fileName, true)) {
            fw.write(e.toCSV() + "\n");
        } catch (IOException ex) {
            System.out.println("Error saving expense.");
        }
    }

    private void loadExpenses() {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    expenses.add(new Expense(parts[0], parts[1], Double.parseDouble(parts[2])));
                }
            }
        } catch (IOException e) {

        }
    }
} 













