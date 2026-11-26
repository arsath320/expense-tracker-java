package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

import model.Transaction;
import util.DBConnection;

public class TransactionDAO {

    public void insertTransaction(Transaction transaction) {
        String sql = "INSERT INTO transactions(user_id,category_id,amount,type,description,transaction_date) VALUES (?,?,?,?,?,?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setInt(1, transaction.getUserId());
            preparedStatement.setInt(2, transaction.getCategoryId());
            preparedStatement.setDouble(3, transaction.getAmount());
            preparedStatement.setString(4, transaction.getType());
            preparedStatement.setString(5, transaction.getDescription());
            preparedStatement.setDate(6, transaction.getTransactionDate());

            preparedStatement.executeUpdate();

            System.out.println("Transaction Added Successfully");

        } catch (SQLException e) {
            System.out.println("Error adding transaction: " + e.getMessage());
        }
    }

    public void viewTransaction() {
        String sql = "SELECT * FROM transactions";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {

                System.out.println("Transaction ID : " + resultSet.getInt("transaction_id"));
                System.out.println("User ID : " + resultSet.getInt("user_id"));
                System.out.println("Category ID : " + resultSet.getInt("category_id"));
                System.out.println("Amount : " + resultSet.getDouble("amount"));
                System.out.println("Type : " + resultSet.getString("type"));
                System.out.println("Description : " + resultSet.getString("description"));
                System.out.println("Date : " + resultSet.getDate("transaction_date"));

                System.out.println("-----------------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Error viewing transactions: " + e.getMessage());
        }
    }

    public void updateTransaction(int transactionId, double amount, String description) {
        String sql = "UPDATE transactions SET amount = ?, description = ? WHERE transaction_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setDouble(1, amount);
            preparedStatement.setString(2, description);
            preparedStatement.setInt(3, transactionId);

            int rows = preparedStatement.executeUpdate();

            if (rows > 0) {
                System.out.println("Transaction Updated Successfully");
            } else {
                System.out.println("Transaction ID not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error updating transaction: " + e.getMessage());
        }
    }

    public void deleteTransaction(int transactionId) {
        String sql = "DELETE FROM transactions WHERE transaction_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setInt(1, transactionId);

            int rows = preparedStatement.executeUpdate();

            if (rows > 0) {
                System.out.println("Transaction Deleted Successfully");
            } else {
                System.out.println("Transaction ID not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error deleting transaction: " + e.getMessage());
        }
    }

    public void showTotalIncome() {
        String sql = "SELECT SUM(amount) AS total_income FROM transactions WHERE type = 'INCOME'";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            if (resultSet.next()) {
                double income = resultSet.getDouble("total_income");
                System.out.println("Total Income : " + income);
            }

        } catch (SQLException e) {
            System.out.println("Error calculating income: " + e.getMessage());
        }
    }

    public void showTotalExpense() {
        String sql = "SELECT SUM(amount) AS total_expense FROM transactions WHERE type = 'EXPENSE'";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            if (resultSet.next()) {
                double expense = resultSet.getDouble("total_expense");
                System.out.println("Total Expense : " + expense);
            }

        } catch (SQLException e) {
            System.out.println("Error calculating expense: " + e.getMessage());
        }
    }

    public void showBalance() {
        String sql = "SELECT " +
                "SUM(CASE WHEN type = 'INCOME' THEN amount ELSE 0 END) - " +
                "SUM(CASE WHEN type = 'EXPENSE' THEN amount ELSE 0 END) AS balance " +
                "FROM transactions";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            if (resultSet.next()) {
                double balance = resultSet.getDouble("balance");
                System.out.println("Current Balance : " + balance);
            }

        } catch (SQLException e) {
            System.out.println("Error calculating balance: " + e.getMessage());
        }
    }
}

