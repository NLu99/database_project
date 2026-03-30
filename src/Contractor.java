import java.sql.*;

/**
 * Handles information associated with individual contractors.
 */

public class Contractor {

  // attributes
  String name;
  String tel_nr;
  String email;
  String addr;
  String prov;

  public Contractor(String name, String tel_nr, String email, String addr, String prov) {
    this.name = name;
    this.tel_nr = tel_nr;
    this.email = email;
    this.addr = addr;
    this.prov = prov;
  }

  // DB methods

  // DELETE
  public static void deleteContr(Connection conn, String name) throws SQLException {
    String instr = "DELETE FROM contractors WHERE contr_name LIKE ?";
    String nameSearch = "%" + name + "%";

    PreparedStatement pstmt = conn.prepareStatement(instr);
    pstmt.setString(1, nameSearch);
    pstmt.executeUpdate();

    System.out.println("> Contractor deleted.");
    System.out.println();
  }

  // PRINT table
  public static void showContractors(Connection conn) throws SQLException {

    String sql = "SELECT * FROM contractors";
    Statement stmt = conn.createStatement();
    ResultSet rs = stmt.executeQuery(sql);
    System.out.println("Contractors: ");

    while (rs.next()) {
      String name = rs.getString("contr_name");
      String nr = rs.getString("tel_nr");
      String email = rs.getString("email");
      String addr = rs.getString("contr_address");
      String prov = rs.getString("contr_province");

      System.out.println(name + ", " + nr + ", " + email + ", " + addr + ", " + prov);
    }
    System.out.println();
  }
}
