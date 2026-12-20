package javafx.exam;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    
    private static final String TABLE = "TABLE_PRODUCTS";
    private static final String PASSWORD = "12345";

    public static Connection DBConnection() {

        Connection connection = null;

        try {
            
            Class.forName("oracle.jdbc.driver.OracleDriver");
            connection = DriverManager.getConnection("jdbc:oracle:thin:"+ TABLE +"/"+ PASSWORD +"@localhost:1521/XE");
        } catch (Exception e) {
            System.out.println(e.toString());
        }

        return connection;
    }
}
