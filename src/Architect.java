import java.sql.*;

/**
 * Handles information associated with individual architects.
 */

public class Architect {
  
  // attributes
  String arch_name;
  String tel_nr;
  String email;
  String arch_address;
  String arch_province;

  public Architect(String arch_name, String tel_nr, String email, String arch_address, String arch_province) {
    this.arch_name = arch_name;
    this.tel_nr = tel_nr;
    this.email = email;
    this.arch_address = arch_address;
    this.arch_province = arch_province;
  }

  // DB methods

  // DELETE
  public static void deleteArch(Connection conn, String name) throws SQLException {
    String instr = "DELETE FROM architects WHERE arch_name LIKE ?";
    // search for partial string so that the whole name doesn't need to be entered:
    String nameSearch = "%" + name + "%";

    PreparedStatement pstmt = conn.prepareStatement(instr);
    pstmt.setString(1, nameSearch);
    pstmt.executeUpdate();

    System.out.println("> Architect deleted.");
    System.out.println();
  }

  // PRINT table
  public static void showArchitects(Connection conn) throws SQLException {

    String sql = "SELECT * FROM architects";
    Statement stmt = conn.createStatement();
    ResultSet rs = stmt.executeQuery(sql);
    System.out.println("Architecs: ");

    while (rs.next()) {
      String name = rs.getString("arch_name");
      String nr = rs.getString("tel_nr");
      String email = rs.getString("email");
      String addr = rs.getString("arch_address");
      String prov = rs.getString("arch_province");

      System.out.println(name + ", " + nr + ", " + email + ", " + addr + ", " + prov);
    }
    System.out.println();
  }

}
