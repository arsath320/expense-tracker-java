package main;

import java.util.Scanner;
import java.sql.Date;
import model.Transaction;
import dao.TransactionDAO;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;


public class Main{
    
    public static void main(String[] args) {
         
        Scanner sc=new Scanner(System.in);
        TransactionDAO dao=new TransactionDAO();
         
        while(true){
        System.out.println("\n==========Expense Tracker=========");
        System.out.println("1. Add Transaction");
        System.out.println("2. View Transactions");
        System.out.println("3. Update Transaction");
        System.out.println("4. Delete Transcation");
        System.out.println("5. Show Total Income");
        System.out.println("6. Show Total Expense");
        System.out.println("7. Show Balance");
        System.out.println("8. Exit");

        System.out.println("Enter your choice");

        int choice=sc.nextInt();

    switch (choice) {

    case 1:
        System.out.println("Enter User ID: ");
        int userId=sc.nextInt();

        System.out.println("Enter Category ID: ");
        int categoryId=sc.nextInt();

        double amount;
        while (true) {
            System.out.println("Enter Amount: ");

            if (sc.hasNextDouble()) {
                amount = sc.nextDouble();
                if (amount > 0) {
                    break;
                } else {
                    System.out.println("Amount must be greater than zero!");
                }
            } else {
                System.out.println("Please enter a valid number!");
                sc.next();
            }
        }
        String type;
        while (true) {
            System.out.println("Enter Type (INCOME/EXPENSE): ");
            type = sc.next().toUpperCase();

            if (type.equals("INCOME") || type.equals("EXPENSE")) {
                break;
            } else {
                System.out.println("Invalid type! Enter INCOME or EXPENSE.");
            }
        }
        sc.nextLine();

        System.out.println("Enter Description: ");
        String description=sc.nextLine();

        String date;
        while (true) {
            System.out.println("Enter Date (yyyy-mm-dd):");
            date = sc.nextLine();
            try {
                LocalDate.parse(date);
                break;
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date! Please enter yyyy-MM-dd.");
            }
        }

        Transaction transaction = new Transaction(
         userId,
         categoryId,
         amount,
         type,
         description,
         Date.valueOf(date));

        dao.insertTransaction(transaction);

        break;

    case 2:
        dao.viewTransaction();
        break;

    case 3:

    System.out.print("Enter Transaction ID: ");
    int transactionId = sc.nextInt();

    System.out.print("Enter New Amount: ");
    double newAmount = sc.nextDouble();

    sc.nextLine();

    System.out.print("Enter New Description: ");
    String newDescription = sc.nextLine();

    dao.updateTransaction(transactionId, newAmount, newDescription);

    break;

    case 4:

    System.out.print("Enter Transaction ID to Delete: ");
    int deleteId = sc.nextInt();

    dao.deleteTransaction(deleteId);

    break;

    case 5:
        dao.showTotalIncome();
        break;

    case 6:
        dao.showTotalExpense();
        break;

    case 7:
        dao.showBalance();
        break;

    case 8:
        System.out.println("Thank You!");
        sc.close();
        return;

    default:
        System.out.println("Invalid Choice");
}
   }
} 
}