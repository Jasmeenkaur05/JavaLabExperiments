import java.sql.*;

public class Lab_34_36_PreparedStatementDemo {
    static final String URL = "jdbc:mysql://localhost:3306/college_db";
    static final String USER = "root";
    static final String PASS = "root";

    public static void main(String[] args) throws SQLException {
        try (Connection con = DriverManager.getConnection(URL, USER, PASS)) {

            // 1. INSERT using ? placeholders (Prevents SQL Injection & compiles faster)
            String insertSQL = "INSERT INTO Student (id, name, course, marks) VALUES (?, ?, ?, ?)";
            try (PreparedStatement ps = con.prepareStatement(insertSQL)) {
                ps.setInt(1, 201);
                ps.setString(2, "Neha");
                ps.setString(3, "MCA");
                ps.setDouble(4, 91.0);
                ps.executeUpdate();
                System.out.println("Inserted using PreparedStatement.");
            }

            // 2. SEARCH using ? placeholder
            String searchSQL = "SELECT * FROM Student WHERE id = ?";
            try (PreparedStatement ps = con.prepareStatement(searchSQL)) {
                ps.setInt(1, 201);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    System.out.println("Found: " + rs.getString("name") + " (" + rs.getDouble("marks") + ")");
                }
            }

            // 3. UPDATE using ? placeholder
            String updateSQL = "UPDATE Student SET marks = ? WHERE id = ?";
            try (PreparedStatement ps = con.prepareStatement(updateSQL)) {
                ps.setDouble(1, 96.5);
                ps.setInt(2, 201);
                ps.executeUpdate();
                System.out.println("Updated marks using PreparedStatement.");
            }

        }
    }
}
