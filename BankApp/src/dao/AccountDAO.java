package dao;

import java.sql.*;
import model.Account;

public class AccountDAO {
    private Connection conn;

    public AccountDAO() {
        try {
            // Load SQLite JDBC driver
            Class.forName("org.sqlite.JDBC");

            // Connect to SQLite file-based database
            conn = DriverManager.getConnection("jdbc:sqlite:bank.db");

            // Create table if not exists
            String sql = "CREATE TABLE IF NOT EXISTS accounts (" +
                         "account_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                         "name TEXT NOT NULL," +
                         "balance REAL DEFAULT 0)";
            Statement stmt = conn.createStatement();
            stmt.execute(sql);

            System.out.println("Database connected successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Create account
    public void createAccount(String name, double balance) {
        String sql = "INSERT INTO accounts(name, balance) VALUES(?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setDouble(2, balance);
            pstmt.executeUpdate();
            System.out.println("Account created successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Deposit
    public void deposit(int accountId, double amount) {
        String sql = "UPDATE accounts SET balance = balance + ? WHERE account_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDouble(1, amount);
            pstmt.setInt(2, accountId);
            int updated = pstmt.executeUpdate();
            if (updated > 0) System.out.println("Deposit successful!");
            else System.out.println("Account not found!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Withdraw
    public void withdraw(int accountId, double amount) {
        try {
            conn.setAutoCommit(false);

            String select = "SELECT balance FROM accounts WHERE account_id = ?";
            PreparedStatement pstmt1 = conn.prepareStatement(select);
            pstmt1.setInt(1, accountId);
            ResultSet rs = pstmt1.executeQuery();

            if (rs.next()) {
                double balance = rs.getDouble("balance");
                if (balance >= amount) {
                    String update = "UPDATE accounts SET balance = balance - ? WHERE account_id = ?";
                    PreparedStatement pstmt2 = conn.prepareStatement(update);
                    pstmt2.setDouble(1, amount);
                    pstmt2.setInt(2, accountId);
                    pstmt2.executeUpdate();
                    conn.commit();
                    System.out.println("Withdrawal successful!");
                } else {
                    System.out.println("Insufficient balance!");
                    conn.rollback();
                }
            } else {
                System.out.println("Account not found!");
            }
        } catch (SQLException e) {
            try { conn.rollback(); } catch (SQLException ex) {}
            e.printStackTrace();
        } finally {
            try { conn.setAutoCommit(true); } catch (SQLException e) {}
        }
    }

    // Check balance
    public void checkBalance(int accountId) {
        String sql = "SELECT * FROM accounts WHERE account_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, accountId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                System.out.println("Account ID: " + rs.getInt("account_id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Balance: " + rs.getDouble("balance"));
            } else {
                System.out.println("Account not found!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
