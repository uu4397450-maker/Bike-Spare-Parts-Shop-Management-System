package loginpage;

import java.sql.Connection;
import java.sql.DriverManager;

public class login_db {

    public static Connection connectdb() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection connect = DriverManager.getConnection("jdbc:mysql://localhost/bms_login", "root", "");
            return connect;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }

    }

}
 