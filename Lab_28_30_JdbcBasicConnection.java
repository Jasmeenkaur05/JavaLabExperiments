import java.sql.*;

public class Lab_28_30_JdbcBasicConnection {
    // Update DB URL, username, and password according to your MySQL/H2 setup
    static final String URL = "jdbc:mysql://localhost:3306/college_db";
    static final String USER = "root";
    static final String PASS = "root";

    public static void main(String[] args) {
        String createSQL = "CREATE TABLE IF NOT EXISTS Student (id INT PRIMARY KEY, name VARCHAR(50), course VARCHAR(50), marks DOUBLE)";
        String insertSQL = "INSERT IGNORE INTO Student VALUES (1, 'Aman', 'BCA', 88.5)";
        String selectSQL = "SELECT * FROM Student";

        // Try-with-resources automatically closes Connection, Statement, and ResultSet
        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             Statement stmt = con.createStatement()) {

            stmt.executeUpdate(createSQL);
            stmt.executeUpdate(insertSQL);

            try (ResultSet rs = stmt.executeQuery(selectSQL)) {
                System.out.println("ID | Name | Course | Marks");
                while (rs.next()) {
                    System.out.println(rs.getInt("id") + " | " + rs.getString("name") + " | " +
                                       rs.getString("course") + " | " + rs.getDouble("marks"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
