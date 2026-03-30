import java.sql.*;
import java.util.Scanner;

/**
 * Presents main menu actions and calls relevant functions based on user input.
 */

public class Actions {

  public static void Select(Connection conn, Scanner sc) throws SQLException {

    int num;

    // run loop while exit is not selected
    do {
      // show menu options
      System.out.println("What would you like to do?");
      System.out.println("1 - Add");
      System.out.println("2 - Search for Project");
      System.out.println("3 - Update Person");
      System.out.println("4 - Update Project");
      System.out.println("5 - Show table");
      System.out.println("6 - Show WIP projects");
      System.out.println("7 - Delete");
      System.out.println("0 - Exit");

      // Read input and parse it to an integer
      num = Integer.parseInt(sc.nextLine());
      
      /**
       * Use input to determine which action should be executed.
       */

      switch (num) {
      case 1:
        // ADD
        DBMethods.AddNew(conn, sc);
        break;

      case 2:
        // SEARCH FOR PROJECT
        DBMethods.SearchProj(conn, sc);
        break;

      case 3:
        // UPDATE PERSON
        DBMethods.UpdatePerson(conn, sc);
        break;

      case 4:
        // UPDATE PROJECT
        Project.updateProj(conn, sc);
        break;

      case 5:
        // SHOW TABLE
        DBMethods.showTable(conn, sc);
        break;

      case 6:
        // Show WIP projects
        DBMethods.dateFilter(conn, sc);
        break;

      case 7:
        // DELETE
        DBMethods.delete(conn, sc);

        break;

      default:
        System.out.println("Terminal closed.");

      }
    } while (num != 0);
  }

}
