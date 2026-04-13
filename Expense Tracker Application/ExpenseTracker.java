import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class Expense {
    int expenseId;
    String expenseName;
    String category;
    double amount;

    // Constructor
    Expense(int id, String name, String cat, double amt) {
        expenseId = id;
        expenseName = name;
        category = cat;
        amount = amt;
    }

    // Display method
    void displayExpense() {
        System.out.println(expenseId + ". " + expenseName + " (" + category + ") - ₹" + amount);
    }
}

public class ExpenseTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Expense[] arr = new Expense[100]; // array storage
        int count = 0;
        int choice;

        do {
            System.out.println("\nTrack Your Daily Expenses Here");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Edit Expense");
            System.out.println("4. Delete Expense");
            System.out.println("5. Total Spending");
            System.out.println("6. Category Summary");
            System.out.println("0. Exit");
            
            
            choice = sc.nextInt();

            // ADD
            if (choice == 1) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();

                sc.nextLine(); // clear buffer
                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Category: ");
                String cat = sc.nextLine();

                System.out.print("Enter Amount: ");
                double amt = sc.nextDouble();

                if (amt > 0 && !cat.isEmpty()) {
                    arr[count] = new Expense(id, name, cat, amt);
                    count++;
                } else {
                    System.out.println("Invalid input!");
                }
            }

            // VIEW
            else if (choice == 2) {
                for (int i = 0; i < count; i++) {
                    arr[i].displayExpense();
                }
            }

            // EDIT
            else if (choice == 3) {
                System.out.print("Enter ID to edit: ");
                int id = sc.nextInt();

                for (int i = 0; i < count; i++) {
                    if (arr[i].expenseId == id) {
                        sc.nextLine();
                        System.out.print("New Name: ");
                        arr[i].expenseName = sc.nextLine();

                        System.out.print("New Category: ");
                        arr[i].category = sc.nextLine();

                        System.out.print("New Amount: ");
                        arr[i].amount = sc.nextDouble();
                    }
                }
            }

            // DELETE
            else if (choice == 4) {
                System.out.print("Enter ID to delete: ");
                int id = sc.nextInt();

                for (int i = 0; i < count; i++) {
                    if (arr[i].expenseId == id) {
                        // shift elements
                        for (int j = i; j < count - 1; j++) {
                            arr[j] = arr[j + 1];
                        }
                        count--;
                        System.out.println("Deleted!");
                        break;
                    }
                }
            }

            // TOTAL
            else if (choice == 5) {
                double total = 0;
                for (int i = 0; i < count; i++) {
                    total += arr[i].amount;
                }
                System.out.println("Total Spending: Rs." + total);
            }

           
        // CATEGORY SUMMARY 
            else if (choice == 6) {

            HashMap<String, Double> map = new HashMap<>();

         for (int i = 0; i < count; i++) {
           String cat = arr[i].category;
           double amt = arr[i].amount;

           if (map.containsKey(cat)) {
            map.put(cat, map.get(cat) + amt);
            } else {
            map.put(cat, amt);
        }
    }

         System.out.println("Category-wise Summary:");
    
        for (Map.Entry<String, Double> entry : map.entrySet()) {
        System.out.println(entry.getKey() + ": Rs."  + entry.getValue());
    }
}

        } while (choice != 0);

        sc.close();
    }
}