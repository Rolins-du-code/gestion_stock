package gestion_stocks;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    public static Connection getConnection() throws SQLException {
      try {
            String url = "jdbc:mysql://localhost:3306/gestion_stock";
            String username = "roli";
            String password = "roli@99";
            Connection  conn =  DriverManager.getConnection(url, username, password);
            System.out.println("Connection a la base de donnees reussie!");
            return conn;
      } catch (SQLException e) {
        System.out.println("Connection failed: " + e.getMessage());
        e.printStackTrace();
      }

      return null;
    }
}


