import java.sql.*;
import java.util.Scanner;

/**
 * Contains attributes, constructor and database methods to create and modify
 * records in the 'details' and 'project' tables.
 */

public class Project {

  // attributes
  int erf;
  String proj_name;
  String manager;
  String contr;
  String arch;
  String dl;
  String client;
  String type;
  String addr;
  String prov;
  int cost;
  int paid;

  // constructor
  public Project(int erf, String proj_name, String manager, String contr, String arch, String dl, String client,
      String type, String addr, String prov, int cost, int paid) {
    proj_name = this.proj_name;
    manager = this.manager;
    contr = this.contr;
    arch = this.arch;
    dl = this.dl;
    client = this.client;
    type = this.type;
    addr = this.addr;
    prov = this.prov;
    cost = this.cost;
    paid = this.paid;
  }

  // DB methods

  // ADD
  public static void addProj(Connection conn, Scanner sc) throws SQLException {

    /**
     * Takes all input associated with a project and stores the record in the
     * relevant tables.
     */

    System.out.println("Add Project:");

    System.out.println("Erf Number:");
    int erf = Integer.parseInt(sc.nextLine());

    System.out.println("Project Name:");
    String proj = sc.nextLine();

    System.out.println("Project Manager:");
    String manager = sc.nextLine();

    System.out.println("Contractor:");
    String contr = sc.nextLine();

    System.out.println("Architect:");
    String arch = sc.nextLine();

    System.out.println("Deadline:");
    String dl = sc.nextLine();

    System.out.println("Customer Name:");
    String name = sc.nextLine();

    System.out.println("Project Type:");
    String type = sc.nextLine();

    System.out.println("Project Address:");
    String addr = sc.nextLine();

    String prov = DBMethods.addProv(conn, sc);

    System.out.println("Total Cost:");
    int cost = Integer.parseInt(sc.nextLine());

    System.out.println("Paid to Date:");
    int paid = Integer.parseInt(sc.nextLine());

    // instruction
    String details = "INSERT IGNORE INTO details VALUES (?,?,?,?,?,?,?)";

    PreparedStatement stmt1 = conn.prepareStatement(details);
    // assign values to the ?
    stmt1.setString(1, proj);
    stmt1.setString(2, name);
    stmt1.setString(3, type);
    stmt1.setString(4, addr);
    stmt1.setString(5, prov);
    stmt1.setInt(6, cost);
    stmt1.setInt(7, paid);
    stmt1.executeUpdate();

    // Generate project name if not given
    if (proj.trim().isEmpty()) {
      // take the last name from the customer's name column and concatenate it with
      // the project type to generate a project name
      String instr = "UPDATE details SET proj_name = CONCAT(SUBSTRING_INDEX(cust_name, ' ', -1), ' ', type) "
          + "WHERE cust_name = ? AND type = ?";
      PreparedStatement stmt = conn.prepareStatement(instr);
      stmt.setString(1, name);
      stmt.setString(2, type);

      stmt.executeUpdate();

      // update the variable by concatenating the last name and type
      proj = name.substring(name.lastIndexOf(" ") + 1) + " " + type;
    }

    String project = "INSERT IGNORE INTO project VALUES (?,?,?,?,?,?)";
    PreparedStatement stmt2 = conn.prepareStatement(project);
    stmt2.setInt(1, erf);
    stmt2.setString(2, proj);
    stmt2.setString(3, manager);
    stmt2.setString(4, contr);
    stmt2.setString(5, arch);
    stmt2.setString(6, dl);
    stmt2.executeUpdate();

    System.out.println("> Project added.");
    System.out.println();

  }

  public static void updateProj(Connection conn, Scanner sc) throws SQLException {

    /**
     * Updates a project's information based on user input.
     */

    System.out.println("Find project by:");
    System.out.println("1 - Project NAME");
    System.out.println("2 - Project NUMBER");

    // get input
    int choice = Integer.parseInt(sc.nextLine());
    String whereColumn;
    Object whereValue;

    if (choice == 1) {
      System.out.print("Enter project name: ");
      whereColumn = "proj_name";
      whereValue = sc.nextLine();

    } else if (choice == 2) {
      System.out.print("Enter project number: ");
      whereColumn = "erf_nr";
      whereValue = Integer.parseInt(sc.nextLine());

    } else {
      System.out.println("Invalid option.");
      return;
    }

    System.out.println("Select what needs to be updated:");
    System.out.println("A - Project Manager");
    System.out.println("B - Contractor");
    System.out.println("C - Architect");
    System.out.println("D - Deadline");
    System.out.println("E - Status");

    String input = sc.nextLine().toUpperCase();

    switch (input) {

    case "A":
      updateField(conn, sc, "proj_manager", whereColumn, whereValue);
      break;

    case "B":
      updateField(conn, sc, "contr_name", whereColumn, whereValue);
      break;

    case "C":
      updateField(conn, sc, "arch_name", whereColumn, whereValue);
      break;

    case "D":
      updateField(conn, sc, "deadline", whereColumn, whereValue);
      break;

    case "E":
      updateStat(conn, sc, whereColumn, whereValue);
      break;

    default:
      System.out.println("Invalid selection.");
    }
  }

  // helper method to update values
  private static void updateField(Connection conn, Scanner sc, String column, String whereColumn, Object whereValue)
      throws SQLException {
    
    /**
     * Helper method to update generic fields.
     */

    System.out.print("Enter new value: ");
    String newValue = sc.nextLine();

    String sql = "UPDATE project SET " + column + " = ? WHERE " + whereColumn + " = ?";

    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
      // insert the new value
      pstmt.setString(1, newValue);

      // determine whether the column is of the type integer or string
      if (whereValue instanceof Integer) {
        // if integer, cast the object to integer
        pstmt.setInt(2, (Integer) whereValue);
      } else {
        // otherwise it must be a string
        pstmt.setString(2, (String) whereValue);
      }

      pstmt.executeUpdate();
      System.out.println("> Update successful.");

    }
  }

// UPDATE STATUS
  public static void updateStat(Connection conn, Scanner sc, String whereCol, Object whereVal) throws SQLException {
    
    /**
     * Helper method to update a project's status and add a date of completion.
     */
    
    System.out.println("Set status:");
    System.out.println("1 - WIP");
    System.out.println("2 - DONE");

    int setStat = Integer.parseInt(sc.nextLine());

    // if setStat == 1, set status as "WIP", otherwise set it as "DONE"
    String status = (setStat == 1) ? "WIP" : "DONE";

    String sql = "UPDATE project SET status = ? WHERE " + whereCol + " = ?";

    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
      // set status value
      pstmt.setString(1, status);

      // check data type
      if (whereVal instanceof Integer) {
        pstmt.setInt(2, (Integer) whereVal);
      } else {
        pstmt.setString(2, (String) whereVal);
      }

      pstmt.executeUpdate();
      System.out.println();
    }

    if (setStat == 2) {
// get date of completion
      System.out.print("Project completion date (YYYY-MM-DD): ");
      String date = sc.nextLine();

      String doneDate = "UPDATE project SET completed = ? WHERE " + whereCol + " = ?";

      try (PreparedStatement pstmt = conn.prepareStatement(doneDate)) {
        // set first value
        pstmt.setString(1, date);

        if (whereVal instanceof Integer) {
          pstmt.setInt(2, (Integer) whereVal);
        } else {
          pstmt.setString(2, (String) whereVal);
        }
        pstmt.executeUpdate();
      }
      System.out.println("> Project marked as completed.");
    } else {
      System.out.println("> Project marked as WIP.");
    }

    System.out.println();
  }

// DELETE
  public static void deleteProj(Connection conn, String name) throws SQLException {
    // search for partial string so that the whole name doesn't need to be entered:
    String nameSearch = "%" + name + "%";

    String instr1 = "DELETE FROM project WHERE proj_name LIKE ?";

    PreparedStatement pstmt1 = conn.prepareStatement(instr1);
    pstmt1.setString(1, nameSearch);
    pstmt1.executeUpdate();

    System.out.println("> Project deleted.");
    System.out.println();
  }

  // SHOW PROJECTS
  public static void showProj(Connection conn) throws SQLException {
    
    /**
     * Prints the 'projects' and 'details' tables.
     */
    
    // join tables project and details to give show all relevant info
    String sql = "SELECT p.erf_nr, p.proj_name, d.type, d.str_address, d.province, d.cust_name, d.cost, d.paid, "
        + "p.proj_manager, p.contr_name, p.arch_name, " + "p.status, p.deadline " + "FROM project AS p "
        + "LEFT JOIN details AS d ON p.proj_name = d.proj_name";

    Statement stmt = conn.createStatement();
    ResultSet rs = stmt.executeQuery(sql);
    System.out.println("Projects: ");

    while (rs.next()) {
      System.out.println(rs.getInt("erf_nr") + ", " + rs.getString("proj_name") + ", " + rs.getString("type") + ", "
          + rs.getString("str_address") + ", " + rs.getString("province") + ", " + rs.getString("proj_manager") + ", "
          + rs.getString("contr_name") + ", " + rs.getString("arch_name") + ", " + rs.getString("cust_name") + ", "
          + rs.getString("status") + ", " + rs.getDate("deadline") + ", " + rs.getInt("cost") + ", "
          + rs.getInt("paid"));
    }
    rs.close();
    stmt.close();
    System.out.println();
  }
}
