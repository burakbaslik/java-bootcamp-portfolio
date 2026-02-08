package WeekOne.PartFive;

import java.sql.*;

public class JdbcTest {
    public static void main(String[] args) {
        // JDBC bağlantı bilgileri
        String url = System.getenv("DB_URL");
        String username = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        if (url == null)
            url = "jdbc:mysql://localhost:3306/jss2025";
        if (username == null)
            username = "root";
        if (password == null)
            password = ""; // Default empty, not hardcoded secret

        String query = "SELECT * FROM jss_2025_students";

        try (Connection conn = DriverManager.getConnection(url, username, password);
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(query)) {

            // ResultSet içeriğini yazdır
            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();

            while (rs.next()) {
                for (int i = 1; i <= columnCount; i++) {
                    System.out.print(metaData.getColumnName(i) + ": " + rs.getString(i) + " | ");
                }
                System.out.println();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}