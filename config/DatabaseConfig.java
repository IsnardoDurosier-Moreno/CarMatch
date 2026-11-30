<<<<<<< HEAD
package config;

import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.SQLFeatureNotSupportedException;
import java.util.logging.Logger;
import javax.sql.DataSource;

public class DatabaseConfig {
    private final DataSource dataSource;

    public DatabaseConfig() {
        this(fromEnvironment());
    }

    public DatabaseConfig(DbSettings settings) {
        this.dataSource = new SimpleDriverManagerDataSource(
                settings.jdbcUrl(), settings.username(), settings.password());
    }

    public DataSource getDataSource() {
        return dataSource;
    }

    public void close() {
        // Standard DriverManager connections close individually when each Connection closes
    }

    private static DbSettings fromEnvironment() {
        String url = getenv("DB_URL", "jdbc:postgresql://localhost:5432/car_dealership");
        String user = getenv("DB_USER", "postgres");
        String password = getenv("DB_PASSWORD", "postgres");
        return new DbSettings(url, user, password);
    }

    private static String getenv(String key, String defaultValue) {
        String value = System.getenv(key);
        return value != null && !value.isBlank() ? value : defaultValue;
    }

    public record DbSettings(String jdbcUrl, String username, String password) {}

    private record SimpleDriverManagerDataSource(String url, String user, String password) implements DataSource {
        @Override
        public Connection getConnection() throws SQLException {
            return DriverManager.getConnection(url, user, password);
        }

        @Override
        public Connection getConnection(String username, String password) throws SQLException {
            return DriverManager.getConnection(url, username, password);
        }

        @Override public PrintWriter getLogWriter() { return null; }
        @Override public void setLogWriter(PrintWriter out) {}
        @Override public void setLoginTimeout(int seconds) {}
        @Override public int getLoginTimeout() { return 0; }
        @Override public Logger getParentLogger() throws SQLFeatureNotSupportedException {
            throw new SQLFeatureNotSupportedException();
        }
        @Override public <T> T unwrap(Class<T> iface) throws SQLException {
            throw new SQLException("Not a wrapper");
        }
        @Override public boolean isWrapperFor(Class<?> iface) { return false; }
    }
}
=======
package config;

public class DatabaseConfig {
    
}
>>>>>>> 633bf677739c510a4736b9d6e98f54819d156d8a
