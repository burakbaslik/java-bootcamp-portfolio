package WeekOne.PartFour.HomeWorkTwoIptal;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.*;
import java.util.Properties;

public class MySQLDataStore implements DataStore {

    private Connection connection;

    public MySQLDataStore() {
        try {
            Properties props = new Properties();
            try (FileInputStream fis = new FileInputStream("config/properties")) {
                props.load(fis);
            } catch (IOException e) {
                System.err.println("config.properties dosyası okunamadı!");
                e.printStackTrace();
                return;
            }

            String url = props.getProperty("db.url");
            String user = props.getProperty("db.user");
            String password = props.getProperty("db.password");

            connection = DriverManager.getConnection(url, user, password);
            System.out.println("MySQL bağlantısı başarılı.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void put(String key, String value) {
        try {
            PreparedStatement stmt = connection.prepareStatement(
                    "REPLACE INTO datastore (`key`, `value`) VALUES (?, ?)"
            );
            stmt.setString(1, key);
            stmt.setString(2, value);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Veri eklenemedi.", e);
        }
    }

    @Override
    public void put(String key, String value, int ttlInSeconds) {
        System.out.println("TTL desteklenmiyor (MySQLDataStore).");
        put(key, value);
    }

    @Override
    public String get(String key) {
        try {
            PreparedStatement stmt = connection.prepareStatement(
                    "SELECT value FROM datastore WHERE `key` = ?"
            );
            stmt.setString(1, key);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getString("value");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Veri alınamadı.", e);
        }
        return null;
    }
}