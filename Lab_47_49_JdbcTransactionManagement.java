import java.sql.*;

public class Lab_47_49_JdbcTransactionManagement {
    static final String URL = "jdbc:mysql://localhost:3306/college_db";
    static final String USER = "root";
    static final String PASS = "root";

    public static void main(String[] args) {
        Connection con = null;
        try {
            con = DriverManager.getConnection(URL, USER, PASS);
            // Disable auto-commit to start a transaction
            con.setAutoCommit(false);

            Statement stmt = con.createStatement();
            // Step 1: Deduct 500 from Account 1
            stmt.executeUpdate("UPDATE Accounts SET balance = balance - 500 WHERE acc_id = 1");

            // Step 2: Add 500 to Account 2
            stmt.executeUpdate("UPDATE Accounts SET balance = balance + 500 WHERE acc_id = 2");

            // Commit both changes together
            con.commit();
            System.out.println("Transaction Successful! Committed.");

        } catch (SQLException e) {
            System.out.println("Transaction Failed! Rolling back...");
            System.out.println("SQL State: " + e.getSQLState());
            System.out.println("Error Code: " + e.getErrorCode());
            System.out.println("Message: " + e.getMessage());
            try {
                if (con != null) {
                    con.rollback();
                }
            } catch (SQLException ex) {
                System.err.println("Rollback failed: " + ex.getMessage());
            }
        }
    }
}
