package SQLconnection;

import java.sql.*;
import java.sql.DriverManager;

public class SQLconnection {
    public Connection getConnection() throws SQLException {
        String url="jdbc:mysql://localhost:3306/student";
        String user="root";
        String pass="root";
        Connection con = DriverManager.getConnection(url,user,pass);
        return con;
    }
}
