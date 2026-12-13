import db_config.DBConnection;
import java.sql.Connection;
import java.sql.SQLException;

public class TestConnection {
    public static void main(String[] args) throws SQLException {
        try (Connection con = DBConnection.getConnection()) {
            System.out.println("Connection Successful!");
        }
    }
}