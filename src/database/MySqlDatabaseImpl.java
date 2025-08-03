package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import util.ConfigLoader;

public class MySqlDatabaseImpl implements IConnection {

    private static final ConfigLoader config = new ConfigLoader();

    private static final String PORT = config.getValueFromKey("DB_PORT");
    private static final String USERNAME = config.getValueFromKey("DB_USER");
    private static final String PASSWORD = config.getValueFromKey("DB_PASSWORD");
    private static final String DATABASE = config.getValueFromKey("DB_DATABASE");
    private static final String ADDRESS = config.getValueFromKey("DB_ADDRESS");

    @Override
    public Connection getConnection() {
        try {
        	String url = String.format("jdbc:mysql://%s:%s/%s?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC", ADDRESS, PORT, DATABASE);
            return DriverManager.getConnection(url, USERNAME, PASSWORD);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void closeConnection() {
        // Implement connection closing logic if necessary
    }
}
