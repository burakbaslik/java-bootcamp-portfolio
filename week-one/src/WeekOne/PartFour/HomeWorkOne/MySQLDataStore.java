package WeekOne.PartFour.HomeWorkOne;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.*;
import java.util.Properties;

public class MySQLDataStore implements DataStore {

    private Connection conn;

    public MySQLDataStore() {
        try {
            // Priority 1: Environment Variables
            String url = System.getenv("DB_URL");
            String user = System.getenv("DB_USER");
            String password = System.getenv("DB_PASSWORD");

            // Priority 2: Config File (Fallback for local dev)
            if (url == null || user == null || password == null) {
                Properties props = new Properties();
                try (FileInputStream fis = new FileInputStream("config/properties")) {
                    props.load(fis);
                    if (url == null)
                        url = props.getProperty("db.url");
                    if (user == null)
                        user = props.getProperty("db.user");
                    if (password == null)
                        password = props.getProperty("db.password");
                } catch (IOException e) {
                    // Ignore if file not found, will fail later if env vars also missing
                }
            }

            if (url == null || user == null || password == null) {
                throw new SQLException("Database credentials not found in Environment Variables or config/properties");
            }

            conn = DriverManager.getConnection(url, user, password);
            System.out.println("MySQL bağlantısı başarılı.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void put(String key, String value) {
        String sql = "INSERT INTO datastore (`key`, `value`) VALUES (?, ?) " +
                "ON DUPLICATE KEY UPDATE `value` = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, key);
            stmt.setString(2, value);
            stmt.setString(3, value);
            stmt.executeUpdate();
            System.out.println("Veri kaydedildi/güncellendi: " + key + " = " + value);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public String get(String key) {
        String sql = "SELECT `value` FROM datastore WHERE `key` = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, key);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getString("value");
            } else {
                return null;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
