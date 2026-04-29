package bank_project;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class AccountDAO {

    public void createAccount(Account acc) throws Exception {
        Connection con = DBConnection.getConnection();
        String sql = "INSERT INTO accounts(name, balance, account_type) VALUES (?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, acc.name);
        ps.setDouble(2, acc.balance);
        ps.setString(3, acc.type);
        ps.executeUpdate();
        System.out.println("Account Created Successfully!");
        con.close();
    }

    public void viewAccounts() throws Exception {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM accounts");

        while (rs.next()) {
            System.out.println(rs.getInt(1) + " | " +
                               rs.getString(2) + " | " +
                               rs.getDouble(3) + " | " +
                               rs.getString(4));
        }
        con.close();
    }

    public void deposit(int id, double amount) throws Exception {
        Connection con = DBConnection.getConnection();
        String sql = "UPDATE accounts SET balance = balance + ? WHERE account_id = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setDouble(1, amount);
        ps.setInt(2, id);
        ps.executeUpdate();

        addTransaction(id, "Deposit", amount);
        System.out.println("Amount Deposited!");
        con.close();
    }

    public void withdraw(int id, double amount) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement check = con.prepareStatement("SELECT balance FROM accounts WHERE account_id=?");
        check.setInt(1, id);
        ResultSet rs = check.executeQuery();

        if (rs.next() && rs.getDouble(1) >= amount) {
            PreparedStatement ps = con.prepareStatement(
                "UPDATE accounts SET balance = balance - ? WHERE account_id=?");
            ps.setDouble(1, amount);
            ps.setInt(2, id);
            ps.executeUpdate();

            addTransaction(id, "Withdraw", amount);
            System.out.println("Withdrawal Successful!");
        } else {
            System.out.println("Insufficient Balance!");
        }
        con.close();
    }

    public void addTransaction(int id, String type, double amount) throws Exception {
        Connection con = DBConnection.getConnection();
        String sql = "INSERT INTO transactions(account_id, type, amount) VALUES (?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ps.setString(2, type);
        ps.setDouble(3, amount);
        ps.executeUpdate();
        con.close();
    }
}
