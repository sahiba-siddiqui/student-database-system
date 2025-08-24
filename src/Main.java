import java.sql.Connection;
import java.sql.DriverManager;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/College"; // replace College with your DB name
        String user = "root"; // your MySQL username
        String password = "root123"; // your MySQL password

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            System.out.println("✅ Connected to MySQL database successfully!");
        } catch (Exception e) {
            System.out.println("❌ Failed to connect to database.");
            e.printStackTrace();
        }
    }
}
