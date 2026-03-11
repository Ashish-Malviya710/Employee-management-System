package empmansys;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class conec {

    public Connection connection;   
    public Statement stmt;         

    public conec() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/empmanasys",
                "root",
                "Ashish7014"
            );

            stmt = connection.createStatement();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    class conn {

        public conn() {
        }
    }
}
