package com.bank;
import java.sql.*;
import java.util.*;

public class AccountDAO {

    public String createAccount(String name, String type, double deposit) {

        String insertSQL = "INSERT INTO accounts (holder_name, account_type, balance) VALUES (?, ?, ?)";
        String updateSQL = "UPDATE accounts SET account_number = ? WHERE account_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement insertStmt = conn.prepareStatement(insertSQL, Statement.RETURN_GENERATED_KEYS)) {
            insertStmt.setString(1, name);
            insertStmt.setString(2, type);
            insertStmt.setDouble(3, deposit);
            insertStmt.executeUpdate();
            ResultSet rs = insertStmt.getGeneratedKeys();

            if (rs.next()) {
                int id = rs.getInt(1);
                String accNo = "ACC" + (1000 + id);

                // Step 4: Update account number in DB
                PreparedStatement updateStmt = conn.prepareStatement(updateSQL);
                updateStmt.setString(1, accNo);
                updateStmt.setInt(2, id);
                updateStmt.executeUpdate();

                System.out.println("Account Created Successfully!");
                System.out.println("Account Number: " + accNo);

                return accNo;
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        return null;
    }

    public Account getAccount(String accNo) {
        String sql = "SELECT * FROM accounts WHERE account_number=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, accNo);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Account(
                        rs.getInt("account_id"),
                        rs.getString("account_number"),
                        rs.getString("holder_name"),
                        rs.getString("account_type"),
                        rs.getDouble("balance")
                );
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        return null;
    }

    public void deposit(String accNo, double amount) {
        String sql = "UPDATE accounts SET balance = balance + ? WHERE account_number=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, amount);
            ps.setString(2, accNo);

            ps.executeUpdate();
            System.out.println("Deposit Successful!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void withdraw(String accNo, double amount) {
        Account acc = getAccount(accNo);

        if (acc == null || acc.getBalance() < amount) {
            System.out.println("Insufficient Balance!");
            return;
        }

        String sql = "UPDATE accounts SET balance = balance - ? WHERE account_number=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, amount);
            ps.setString(2, accNo);

            ps.executeUpdate();
            System.out.println("Withdrawal Successful!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void checkBalance(String accNo) {
        Account acc = getAccount(accNo);

        if (acc != null) {
            System.out.println("Balance: ₹" + acc.getBalance());
        } else {
            System.out.println("Account not found!");
        }
    }

    public void viewAll() {
        String sql = "SELECT * FROM accounts";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                        rs.getString("account_number") + " | " +
                                rs.getString("holder_name") + " | ₹" +
                                rs.getDouble("balance")
                );
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private String generateAccountNumber() {
        return "ACC" + System.currentTimeMillis();
    }
}