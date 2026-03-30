import java.sql.*;
import java.time.LocalDate;
import java.util.Scanner;

/**
 * DBMethods contains most of the methods that interact with the database.
 */

public class DBMethods {

  // ADD record
  public static void AddNew(Connection conn, Scanner sc) throws SQLException {

    /**
     * Adds a new record according to user selection and input.
     */

    System.out.println("What would you like to ADD?");
    System.out.println("A - Add Architect");
    System.out.println("B - Add Contractor");
    System.out.println("C - Add Customer");
    System.out.println("P - Add Project");

    String input = sc.nextLine();

    // variable to get the right table
    String tbl = null;
    // assign table & column names based on selection
    if (input.equalsIgnoreCase("a")) {
      tbl = "architects";
    } else if (input.equalsIgnoreCase("b")) {
      tbl = "contractors";
    } else if (input.equalsIgnoreCase("c")) {
      tbl = "customers";
    }

    if (input.equalsIgnoreCase("a") || input.equalsIgnoreCase("b") || input.equalsIgnoreCase("c")) {
      // get input
      System.out.println("Full name:");
      String name = sc.nextLine();

      System.out.println("Contact number:");
      String contact = sc.nextLine();

      System.out.println("Email:");
      String email = sc.nextLine();

      System.out.println("Address:");
      String addr = sc.nextLine();

      // add province
      String prov = addProv(conn, sc);

      // instruction
      String sql = "INSERT IGNORE INTO " + tbl + " VALUES (?,?,?,?,?)";

      try (PreparedStatement stmt = conn.prepareStatement(sql)) {
        // assign values to the ?
        stmt.setString(1, name);
        stmt.setString(2, contact);
        stmt.setString(3, email);
        stmt.setString(4, addr);
        stmt.setString(5, prov);
        stmt.executeUpdate();

        System.out.println("> Record added.");
        System.out.println();

      }
    } else if (input.equalsIgnoreCase("P")) {
      Project.addProj(conn, sc);
    }

  }

  // UPDATE PERSON
  public static void UpdatePerson(Connection conn, Scanner sc) throws SQLException {

    /**
     * Updates architect, contractor or customer details.
     */

    // options
    System.out.println("What would you like to UPDATE?");
    System.out.println("A - Architect");
    System.out.println("B - Contractor");
    System.out.println("C - Customer");

    // variables to store the right column names
    String tbl = null;
    String col = null;
    String addr = null;
    String prov = null;

    String input = sc.nextLine();

    // assign table & column names based on selection
    if (input.equalsIgnoreCase("a")) {
      tbl = "architects";
      col = "arch_name";
      addr = "arch_address";
      prov = "arch_province";
    } else if (input.equalsIgnoreCase("b")) {
      tbl = "contractors";
      col = "contr_name";
      addr = "contr_address";
      prov = "contr_province";
    } else if (input.equalsIgnoreCase("c")) {
      tbl = "customers";
      col = "cust_name";
      addr = "cust_address";
      prov = "cust_province";
    }

    if (tbl == null) {
      System.out.println("Invalid selection.");
      return;
    }

    // find the record that needs to be updated
    System.out.println("Name:");
    String name = sc.nextLine();
    String nameSearch = "%" + name + "%";

    // specify column
    System.out.println("What would you like to UPDATE?");
    System.out.println("1 - Contact number");
    System.out.println("2 - Email");
    System.out.println("3 - Address");
    System.out.println("4 - Province");

    // Read input and parse it to an integer
    int num = Integer.parseInt(sc.nextLine());

    switch (num) {
    case 1:
      // UPDATE TEL
      // get input
      System.out.println("New contact number:");
      String newTel = sc.nextLine();

      // prepare sql
      String sql = "UPDATE " + tbl + " SET tel_nr = ? WHERE " + col + " LIKE ?";
      PreparedStatement pstmt = conn.prepareStatement(sql);

      // set parameters
      pstmt.setString(1, newTel);
      pstmt.setString(2, nameSearch);
      pstmt.executeUpdate();

      System.out.println("> Update successful.");

      break;

    case 2:
      // UPDATE EMAIL
      // get input
      System.out.println("New email:");
      String newMail = sc.nextLine();

      // prepare sql
      String sql2 = "UPDATE " + tbl + " SET email = ? WHERE " + col + " LIKE ?";
      PreparedStatement pstmt2 = conn.prepareStatement(sql2);

      // set parameters
      pstmt2.setString(1, newMail);
      pstmt2.setString(2, nameSearch);
      pstmt2.executeUpdate();

      System.out.println("> Update successful.");
      break;

    case 3:
      // UPDATE ADDRESS
      // get input
      System.out.println("New address:");
      String newAddr = sc.nextLine();

      // prepare sql
      String sql3 = "UPDATE " + tbl + " SET " + addr + " = ? WHERE " + col + " LIKE ?";
      PreparedStatement pstmt3 = conn.prepareStatement(sql3);

      // set parameters
      pstmt3.setString(1, newAddr);
      pstmt3.setString(2, nameSearch);
      pstmt3.executeUpdate();

      System.out.println("> Update successful.");
      break;

    case 4:
      updateProv(conn, sc, tbl, prov, col, name);

      System.out.println("> Update successful.");
    }
  }

  // ADD PROVINCE
  public static String addProv(Connection conn, Scanner sc) {

    /**
     * Shows a list of provinces to select from.
     * 
     * @return string of the selected province code
     */

    System.out.println("Select a Province:");
    // get input
    System.out.println("A - Eastern Cape (EC):");
    System.out.println("B - Free State (FS):");
    System.out.println("C - Gauteng (GP):");
    System.out.println("D - KwaZulu-Natal (KN):");
    System.out.println("E - Limpopo (LP):");
    System.out.println("F - Mpumalanga (MP):");
    System.out.println("G - Northern Cape (NC):");
    System.out.println("H - North West (NW):");
    System.out.println("I - Western Cape (WC):");

    String select = sc.nextLine();
    String prov = null;

    // assign province code according to selection
    if (select.equalsIgnoreCase("A")) {
      prov = "EC";
    } else if (select.equalsIgnoreCase("B")) {
      prov = "FS";
    } else if (select.equalsIgnoreCase("C")) {
      prov = "GP";
    } else if (select.equalsIgnoreCase("D")) {
      prov = "KN";
    } else if (select.equalsIgnoreCase("E")) {
      prov = "LP";
    } else if (select.equalsIgnoreCase("F")) {
      prov = "MP";
    } else if (select.equalsIgnoreCase("G")) {
      prov = "NC";
    } else if (select.equalsIgnoreCase("H")) {
      prov = "NW";
    } else if (select.equalsIgnoreCase("I")) {
      prov = "WC";
    }
    return prov;
  }

  // UPDATE PROVINCE
  public static String updateProv(Connection conn, Scanner sc, String tbl, String column, String nameColumn,
      String name) throws SQLException {

    /**
     * Updates province code.
     * 
     * @return string of the selected province code
     */

    // get input
    System.out.println("Select a Province:");
    System.out.println("A - Eastern Cape (EC):");
    System.out.println("B - Free State (FS):");
    System.out.println("C - Gauteng (GP):");
    System.out.println("D - KwaZulu-Natal (KN):");
    System.out.println("E - Limpopo (LP):");
    System.out.println("F - Mpumalanga (MP):");
    System.out.println("G - Northern Cape (NC):");
    System.out.println("H - North West (NW):");
    System.out.println("I - Western Cape (WC):");

    String select = sc.nextLine();
    String prov = null;

    // assign province code according to selection
    if (select.equalsIgnoreCase("A")) {
      prov = "EC";
    } else if (select.equalsIgnoreCase("B")) {
      prov = "FS";
    } else if (select.equalsIgnoreCase("C")) {
      prov = "GP";
    } else if (select.equalsIgnoreCase("D")) {
      prov = "KN";
    } else if (select.equalsIgnoreCase("E")) {
      prov = "LP";
    } else if (select.equalsIgnoreCase("F")) {
      prov = "MP";
    } else if (select.equalsIgnoreCase("G")) {
      prov = "NC";
    } else if (select.equalsIgnoreCase("H")) {
      prov = "NW";
    } else if (select.equalsIgnoreCase("I")) {
      prov = "WC";
    }

    String sql = "UPDATE " + tbl + " SET " + column + " = ? WHERE " + nameColumn + " = ?";
    PreparedStatement pstmt3 = conn.prepareStatement(sql);

    // set parameters
    pstmt3.setString(1, prov);
    pstmt3.setString(2, name);
    pstmt3.executeUpdate();

    return prov;

  }

  // DELETE options
  public static void delete(Connection conn, Scanner sc) throws SQLException {

    /**
     * Deletes a record based on user input.
     */

    System.out.println("What would you like to DELETE?");
    System.out.println("A - Architect");
    System.out.println("B - Contractor");
    System.out.println("C - Customer");
    System.out.println("D - Project");

    String input = sc.nextLine();

    if (input.equalsIgnoreCase("a")) {
      System.out.println("Architect name:");
      String arch = sc.nextLine();
      Architect.deleteArch(conn, arch);

    } else if (input.equalsIgnoreCase("b")) {
      System.out.println("Contractor name:");
      String con = sc.nextLine();
      Contractor.deleteContr(conn, con);

    } else if (input.equalsIgnoreCase("c")) {
      System.out.println("Customer name:");
      String cl = sc.nextLine();
      Customer.deleteCl(conn, cl);

    } else if (input.equalsIgnoreCase("d")) {
      System.out.println("Project name:");
      String pr = sc.nextLine();
      Project.deleteProj(conn, pr);
    }
  }

  // SHOW
  public static void showTable(Connection conn, Scanner sc) throws SQLException {

    /**
     * Allows users to select which table they want to see and calls the relevant
     * method.
     */

    System.out.println("Show table:");
    System.out.println("A - Architects");
    System.out.println("B - Contractors");
    System.out.println("C - Customers");
    System.out.println("P - Projects");

    String input = sc.nextLine();

    if (input.equalsIgnoreCase("a")) {
      Architect.showArchitects(conn);
    } else if (input.equalsIgnoreCase("b")) {
      Contractor.showContractors(conn);
    } else if (input.equalsIgnoreCase("c")) {
      Customer.showCustomers(conn);
    } else if (input.equalsIgnoreCase("p")) {
      Project.showProj(conn);
    }
  }

  // SEARCH
  public static void SearchProj(Connection conn, Scanner sc) throws SQLException {

    /**
     * Enables searching for projects by either the name or erf number.
     */

    System.out.println("Search by:");
    System.out.println("1 - Project NAME");
    System.out.println("2 - Project NUMBER");

    int num = Integer.parseInt(sc.nextLine());

    switch (num) {
    case 1:
      System.out.println("Project name:");
      String input = sc.nextLine();
      // search for partial string so that the whole name doesn't need to be entered:
      String nameSearch = "%" + input + "%";

      String sql = "SELECT * FROM project WHERE proj_name Like ?";
      PreparedStatement pstmt = conn.prepareStatement(sql);

      // set parameters
      pstmt.setString(1, nameSearch);

      ResultSet rs = pstmt.executeQuery();

      while (rs.next()) {
        System.out.println(rs.getInt("erf_nr") + ", " + rs.getString("proj_name") + ", " + rs.getString("proj_manager")
            + ", " + rs.getString("contr_name") + ", " + rs.getString("arch_name") + ", " + rs.getString("deadline"));
      }

      break;

    case 2:
      // get input
      System.out.println("Project number (erf number):");
      int nr = Integer.parseInt(sc.nextLine());

      String sql2 = "SELECT * FROM project WHERE erf_nr LIKE ?";
      PreparedStatement pstmt2 = conn.prepareStatement(sql2);

      // set parameters
      pstmt2.setInt(1, nr);

      ResultSet rs2 = pstmt2.executeQuery();

      while (rs2.next()) {
        System.out.println(
            rs2.getInt("erf_nr") + ", " + rs2.getString("proj_name") + ", " + rs2.getString("proj_manager") + ", "
                + rs2.getString("contr_name") + ", " + rs2.getString("arch_name") + ", " + rs2.getString("deadline"));
      }

      break;
    }
  }

// show outstanding projects
  public static void dateFilter(Connection conn, Scanner sc) throws SQLException {

    /**
     * Allows filtering projects based on deadline dates.
     */

    System.out.println("Show projects that are:");
    System.out.println("1 - Incomplete / WIP");
    System.out.println("2 - Past due date");

    int select = Integer.parseInt(sc.nextLine());

    switch (select) {
    case 1:
      // find incomplete projects / not marked as done
      String incomp = "SELECT * FROM project WHERE status = ?";
      PreparedStatement pstmt3 = conn.prepareStatement(incomp);
      pstmt3.setString(1, "WIP");

      ResultSet rs = pstmt3.executeQuery();

      System.out.println("Projects in progress: ");

      // show results
      while (rs.next()) {
        int num = rs.getInt("erf_nr");
        String name = rs.getString("proj_name");
        String man = rs.getString("proj_manager");
        String contr = rs.getString("contr_name");
        String arch = rs.getString("arch_name");
        String dl = rs.getString("deadline");

        System.out.println(num + ", " + name + ", " + man + ", " + contr + ", " + arch + ", " + dl);
      }
      System.out.println();

      rs.close();
      pstmt3.close();
      break;

    case 2:
      // find projects with deadlines before 'today's' date
      String due = "SELECT * FROM project WHERE deadline < ?";
      PreparedStatement pstmt4 = conn.prepareStatement(due);

      // get today
      LocalDate today = LocalDate.now();
      pstmt4.setDate(1, java.sql.Date.valueOf(today));

      ResultSet rs2 = pstmt4.executeQuery();

      System.out.println("Projects past due date: ");

      // show results
      while (rs2.next()) {
        int num = rs2.getInt("erf_nr");
        String name = rs2.getString("proj_name");
        String man = rs2.getString("proj_manager");
        String contr = rs2.getString("contr_name");
        String arch = rs2.getString("arch_name");
        String dl = rs2.getString("deadline");

        System.out.println(num + ", " + name + ", " + man + ", " + contr + ", " + arch + ", " + dl);
      }
      System.out.println();

      rs2.close();
      pstmt4.close();
      break;

    default:

      System.out.println("Invalid selection.");
    }
  }

}
