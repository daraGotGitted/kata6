package ulpgc.software;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DBWrapper {
    Connection conn;
    public DBWrapper(String DB_PATH) throws SQLException {
        this.conn = DriverManager.getConnection(DB_PATH);
    }

    public void addUser(User user) throws SQLException {
        PreparedStatement s = conn.prepareStatement("INSERT INTO users(age, name) VALUES (?,?)");
        s.setInt(1, user.age());
        s.setString(2, user.name());
        s.executeUpdate();
    }
}
