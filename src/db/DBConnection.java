
package db;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        Connection con = null;
        System.out.println("Inside DBConnection");
        try {
            System.out.println("Connection Established 1");
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Connection Established 2");
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/productcatalog",
                    "root",
                    "root123"
            );
            System.out.println("Connection Established");
        } catch(Exception e) {
           System.out.println("Connection Failed");
            e.printStackTrace();
        }

        return con;
    }
}
