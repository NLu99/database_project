import java.sql.*;
import java.util.Scanner;

/**
 * Main class to execute the program.
 */

public class Main {

  public static void main(String[] args) throws ClassNotFoundException {

    try {

      String url = "jdbc:mysql://localhost:3306/poise_pms" + "?useSSL=false" + "&allowPublicKeyRetrieval=true";
      // Connect to the database
      Connection conn = DriverManager.getConnection(url, "otheruser", "swordfish");

      // create scanner to get input
      Scanner sc = new Scanner(System.in);

      Actions.Select(conn, sc);

    } catch (SQLException e) {
      e.printStackTrace();
    }
  }

}
