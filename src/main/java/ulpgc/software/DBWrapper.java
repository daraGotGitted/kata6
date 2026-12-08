package ulpgc.software;

import java.sql.*;

public class DBWrapper {
    Connection conn;
    public DBWrapper(String DB_PATH) throws SQLException {
        this.conn = DriverManager.getConnection(DB_PATH);
    }

    private void clearTable() throws SQLException {
        PreparedStatement s = conn.prepareStatement("DELETE FROM users");
        s.executeUpdate();
    }

    public void addUser(User user) throws SQLException {
        PreparedStatement s = conn.prepareStatement("INSERT INTO users(age, name) VALUES (?,?)");
        s.setInt(1, user.age());
        s.setString(2, user.name());
        s.executeUpdate();
    }

    public void deleteUser(int id) throws SQLException {
        PreparedStatement s = conn.prepareStatement("DELETE FROM users WHERE id=?");
        s.setInt(1, id);
        s.executeUpdate();
    }

    public User getUser(int id) throws SQLException {
        PreparedStatement s = conn.prepareStatement("SELECT * FROM users WHERE id=?");
        s.setInt(1, id);
        ResultSet rs = s.executeQuery();
        if(rs.next()) {
            return new User(rs.getInt("age"), rs.getString("name"));
        }
        return null;
    }

    public void updateUser(int id, String name) throws SQLException {
        PreparedStatement s = conn.prepareStatement("UPDATE users SET name = ? WHERE id = ?");
        s.setString(1, name);
        s.setInt(2, id);
        s.executeUpdate();
    }

    public String getSummary() throws SQLException {
        String sql = "SELECT * FROM users";
        StringBuilder sb = new StringBuilder();
        PreparedStatement s = this.conn.prepareStatement(sql);
        ResultSet rs = s.executeQuery();
        sb.append("ID | Age | Name\n");
        while (rs.next()) {
            sb.append(String.format("%d | %s | %d\n", rs.getInt("id"), rs.getString("name"), rs.getInt("age")));
        }
        return sb.toString();
    }
}
