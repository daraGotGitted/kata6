import ulpgc.software.DBWrapper;
import ulpgc.software.User;

import java.sql.SQLException;

public class Main {
    static void main() throws SQLException {
        DBWrapper w = new DBWrapper("jdbc:sqlite:./src/db/kata6.db");
        //w.addUser(new User(21, "paco"));
        //w.deleteUser(5);
        w.updateUser(1, "yamal");
        System.out.println(w.getSummary());
    }
}
