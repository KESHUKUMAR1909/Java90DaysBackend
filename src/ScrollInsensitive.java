import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class ScrollInsensitive {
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

            // 3️⃣ Create a Statement
            Statement statement = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE , ResultSet.CONCUR_READ_ONLY);

            String queryInsert = "INSERT INTO student (id, name , age) values(2 , 'Ankit' , 221)";
            String updateQuery = "UPDATE student set name='Harsh' where id=2";
            int update = statement.executeUpdate(updateQuery);
            System.out.println("Count " + update);

            // ⚠️ Your table name is `std`, not `student`
            String query = "SELECT * FROM student";

            System.out.println("------ Read Data ------");
            ResultSet rs = statement.executeQuery(query);
             System.out.println("-----Scroll insensitive  , read only ----");
             rs.last();
             System.out.println("Last row "+ rs.getInt("id"));
             System.out.println("last row"+rs.getString("name"));


             rs.absolute(1);
            System.out.println("Second row "+ rs.getInt("id"));
            System.out.println("Second row"+rs.getString("name"));


            rs.beforeFirst();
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
            System.out.print("Exception " + e);
        }
    }
}
