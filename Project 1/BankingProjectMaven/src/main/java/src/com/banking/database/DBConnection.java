package src.com.banking.database;

import java.io.InputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class DBConnection {
	private static final Logger LOGGER = LoggerFactory.getLogger(DBConnection.class);
	
	private static final Properties properties = new Properties();
	
	static {
		try (InputStream input = DBConnection.class.getClassLoader().getResourceAsStream("db.properties")) {
			if (input == null) {
				throw new IOException("db.properties was not found on the classpath");
			}
			properties.load(input);
			if (properties.getProperty("url") == null || properties.getProperty("username") == null) {
				throw new IOException("db.properties must define url and username");
			}
		} catch (IOException e) {
			LOGGER.error("Unable to load database configuration", e);
			throw new ExceptionInInitializerError(e);
		}
	}
	
	public static Connection getConnection() throws SQLException {
		
		String url = properties.getProperty("url");
        String username = properties.getProperty("username");
        String password = properties.getProperty("password");

		try {
			Connection connection = DriverManager.getConnection(url, username, password);
			LOGGER.debug("Database connection established");
			return connection;
		} catch (SQLException e) {
			LOGGER.error("Unable to establish database connection", e);
			throw e;
		}
	}
	
	
}
