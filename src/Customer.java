import java.sql.*;

/**
 * Handles information associated with individual customers.
 */

public class Customer {
  
  // attributes
  String name;
  String tel_nr;
  String email;
  String addr;
  String prov;

  public Customer(String name, String tel_nr, String email, String addr, String prov) {
    this.name = name;
    this.tel_nr = tel_nr;
    this.email = email;
    this.addr = addr;
    this.prov = prov;
  }

  // DB methods

  // DELETE
  public static void deleteCl(Connection conn, String name) throws SQLException {
    String instr = "DELETE FROM customers WHERE cust_name LIKE ?";
    String nameSearch = "%" + name + "%";

    PreparedStatement pstmt = conn.prepareStatement(instr);
    pstmt.setString(1, nameSearch);
    pstmt.executeUpdate();

    System.out.println("> Customer deleted.");
    System.out.println();
  }

  // PRINT table
  public static void showCustomers(Connection conn) throws SQLException {

    String sql = "SELECT * FROM customers";
    Statement stmt = conn.createStatement();
    ResultSet rs = stmt.executeQuery(sql);
    System.out.println("Customers: ");

    while (rs.next()) {
      String name = rs.getString("cust_name");
      String nr = rs.getString("tel_nr");
      String email = rs.getString("email");
      String addr = rs.getString("cust_address");
      String prov = rs.getString("cust_province");

      System.out.println(name + ", " + nr + ", " + email + ", " + addr + ", " + prov);
    }
    System.out.println();
  }
}
