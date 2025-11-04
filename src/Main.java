import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) {
        try {
            // 1️⃣ Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2️⃣ Establish Connection
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/JdbcPr1",
                    "root",
                    "9340179767"
            );

            // 3️⃣ Create a Statement
            Statement statement = con.createStatement();

            // ⚠️ Your table name is `std`, not `student`
            String query = "SELECT * FROM student";

            // 4️⃣ Execute Query
            ResultSet rs = statement.executeQuery(query);

            System.out.println("------ Read Data ------");
            while (rs.next()) {
                System.out.println("id: " + rs.getInt("id"));
                System.out.println("name: " + rs.getString("name"));
                System.out.println("age: " + rs.getInt("age"));
                System.out.println("-----------------------");
            }

            // 5️⃣ Close resources
            rs.close();
            statement.close();
            con.close();

        } catch (Exception e) {
            // ❌ Typo fixed: 'println' (not 'prinln')
            System.out.println("Something went wrong: " + e);
        }
    }
}
