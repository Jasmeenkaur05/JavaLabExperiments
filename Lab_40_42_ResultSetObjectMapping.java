import java.sql.*;
import java.util.ArrayList;

class StudentEntity {
    int id;
    String name;
    double marks;

    StudentEntity(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "StudentEntity{id=" + id + ", name='" + name + "', marks=" + marks + "}";
    }
}

public class Lab_40_42_ResultSetObjectMapping {
    static final String URL = "jdbc:mysql://localhost:3306/college_db";
    static final String USER = "root";
    static final String PASS = "root";

    public static void main(String[] args) throws SQLException {
        ArrayList<StudentEntity> list = new ArrayList<>();

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT id, name, marks FROM Student")) {

            // Map each database row to a Java object
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                double marks = rs.getDouble("marks");

                list.add(new StudentEntity(id, name, marks));
            }

            System.out.println("--- Mapped Java Objects ---");
            for (StudentEntity s : list) {
                System.out.println(s);
            }
        }
    }
}
