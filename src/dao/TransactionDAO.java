package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

import model.Transaction;
import util.DBConnection;

public class TransactionDAO {
    public void insertTransaction(Transaction transaction){

        Connection connection=DBConnection.getConnection();

        String sql="INSERT INTO transactions(user_id,category_id,amount,type,description,transaction_date) VALUES (?,?,?,?,?,?)";

        try{
        PreparedStatement preparedStatement=connection.prepareStatement(sql);

        preparedStatement.setInt(1, transaction.getUserId());
        preparedStatement.setInt(2, transaction.getCategoryId());
        preparedStatement.setDouble(3, transaction.getAmount());
        preparedStatement.setString(4, transaction.getType());
        preparedStatement.setString(5, transaction.getDescription());
        preparedStatement.setDate(6, transaction.getTransactionDate());

        preparedStatement.executeUpdate();
        System.out.println("Transaction Added Succesfully");
        }
        catch(SQLException e){
            e.printStackTrace();
        }

    }

    public void viewTransaction(){
        Connection connection=DBConnection.getConnection();

        String sql="SELECT * FROM transactions";

        try {
            PreparedStatement preparedStatement=connection.prepareStatement(sql);

            ResultSet resultSet=preparedStatement.executeQuery();

            while(resultSet.next()){

                System.out.println("Transaction ID : "+resultSet.getInt("transaction_id"));
                System.out.println("User ID : "+resultSet.getInt("user_id"));
                System.out.println("Category ID : "+resultSet.getInt("category_id"));
                System.out.println("Amount : "+resultSet.getDouble("amount"));
                System.out.println("Type : "+resultSet.getString("type"));
                System.out.println("Description : "+resultSet.getString("description"));
                System.out.println("Date : "+resultSet.getDate("transaction_date"));

                System.out.println("-----------------------------------");
            }
        } 
        catch (SQLException e) {
           e.printStackTrace();
        }
    }

    public void updateTransaction(int transactionId,double amount,String description){
        Connection connection=DBConnection.getConnection();

        String sql="UPDATE transactions SET amount = ?, description = ? WHERE transaction_id = ?";
        
        try {
            PreparedStatement preparedStatement=connection.prepareStatement(sql);

            preparedStatement.setDouble(1, amount);
            preparedStatement.setString(2, description);
            preparedStatement.setInt(3, transactionId);

            preparedStatement.executeUpdate();

            System.out.println("Transaction Updated Successfully");
        } 
        catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteTransaction(int transactionId) {

    Connection connection = DBConnection.getConnection();

    String sql = "DELETE FROM transactions WHERE transaction_id = ?";

    try {

        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setInt(1, transactionId);
        preparedStatement.executeUpdate();

        System.out.println("Transaction Deleted Successfully");

    } catch (SQLException e) {
        e.printStackTrace();
    }
}
    public void showTotalIncome() {

    Connection connection = DBConnection.getConnection();

    String sql = "SELECT SUM(amount) AS total_income FROM transactions WHERE type='INCOME'";

    try {
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        ResultSet resultSet = preparedStatement.executeQuery();
     
        if(resultSet.next()) {
            System.out.println("Total Income : " + resultSet.getDouble("total_income"));
        }
    } 
    catch (SQLException e) {
        e.printStackTrace();
    }
}
    public void showTotalExpense() {

    Connection connection = DBConnection.getConnection();

    String sql = "SELECT SUM(amount) AS total_expense FROM transactions WHERE type='EXPENSE'";

    try {
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        ResultSet resultSet = preparedStatement.executeQuery();

        if(resultSet.next()) {
            System.out.println("Total Expense : " + resultSet.getDouble("total_expense"));
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
}
    public void showBalance() {

    Connection connection = DBConnection.getConnection();

    String sql = "SELECT " +
                 "SUM(CASE WHEN type='INCOME' THEN amount ELSE 0 END) AS total_income, " +
                 "SUM(CASE WHEN type='EXPENSE' THEN amount ELSE 0 END) AS total_expense " +
                 "FROM transactions";

    try {
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        ResultSet resultSet = preparedStatement.executeQuery();

        if(resultSet.next()) {

            double income = resultSet.getDouble("total_income");
            double expense = resultSet.getDouble("total_expense");
            double balance = income - expense;

            System.out.println("Total Income  : " + income);
            System.out.println("Total Expense : " + expense);
            System.out.println("Balance       : " + balance);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
}
}
