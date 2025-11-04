import java.sql.*;

public class PreparedSt1 {

    public static void main(String args[]) {
        try {
            // 1️⃣ Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2️⃣ Establish Connection
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/JdbcPr1",
                    "root",
                    "9340179767"
            );

            String queryInsert = "INSERT INTO student (id, name , age) values(? , ? , ?)";

            // 3️⃣ Create a Statement
            PreparedStatement ps = con.prepareStatement(queryInsert);

            ps.setInt(1, 101);
            ps.setString(2, "Rahul");
            ps.setInt(3, 22);

            ps.executeUpdate();
            ps.setInt(1, 102);
            ps.setString(2, "Sushil");
            ps.setInt(3, 20);

            ps.executeUpdate();
            ps.setInt(1, 103);
            ps.setString(2, "Aman");
            ps.setInt(3, 21);

            ps.executeUpdate();
            ps.setInt(1, 104);
            ps.setString(2, "Yash");
            ps.setInt(3, 23);

            ps.executeUpdate();

            con.close();
        } catch (Exception e) {
            System.out.print("Exception " + e);
        }
    }
}
