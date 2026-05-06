import java.sql.Connection;
import java.sql.DriverManager;
import java.util.TimeZone;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class postgress {
    public static void main(String[] args) {

        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));

        String url = "jdbc:postgresql://localhost:5432/mydb";
        String user = "admin";
        String password = "secret";

        try {
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Connection established successfully!");

            Statement stmt = con.createStatement();

            String createTable = "CREATE TABLE IF NOT EXISTS student (" +
                "id INT PRIMARY KEY, " +
                "name VARCHAR(50), " +
                "age INT, " +
                "course VARCHAR(50)" +
            ")";
            stmt.executeUpdate(createTable);
            System.out.println("Table ready.");

            String query = "INSERT INTO student VALUES (1, 'Aman', 20, 'BCA') ON CONFLICT (id) DO NOTHING";
            int rows = stmt.executeUpdate(query);
            System.out.println(rows + " record inserted.");

            ResultSet rs = stmt.executeQuery("SELECT * FROM student");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id")      + " | " +
                    rs.getString("name") + " | " +
                    rs.getInt("age")     + " | " +
                    rs.getString("course")
                );
            }

            String insertQuery = "INSERT INTO student(id, name, age, course) VALUES (?, ?, ?, ?) ON CONFLICT (id) DO NOTHING";
            PreparedStatement psInsert = con.prepareStatement(insertQuery);
            psInsert.setInt(1, 2);
            psInsert.setString(2, "Neha");
            psInsert.setInt(3, 21);
            psInsert.setString(4, "B.Tech");
            int insertedRows = psInsert.executeUpdate();
            System.out.println(insertedRows + " record inserted.");

            String updateQuery = "UPDATE student SET course = ? WHERE id = ?";
            PreparedStatement psUpdate = con.prepareStatement(updateQuery);
            psUpdate.setString(1, "MCA");
            psUpdate.setInt(2, 1);
            int updatedRows = psUpdate.executeUpdate();
            System.out.println(updatedRows + " record updated.");

            String deleteQuery = "DELETE FROM student WHERE id = ?";
            PreparedStatement psDelete = con.prepareStatement(deleteQuery);
            psDelete.setInt(1, 2);
            int deletedRows = psDelete.executeUpdate();
            System.out.println(deletedRows + " record deleted.");

            con.setAutoCommit(false);
            try {
                stmt.executeUpdate("INSERT INTO student VALUES (3, 'Rahul', 22, 'B.Sc')  ON CONFLICT (id) DO NOTHING");
                stmt.executeUpdate("INSERT INTO student VALUES (4, 'Priya', 21, 'BCA')   ON CONFLICT (id) DO NOTHING");
                con.commit();
                System.out.println("Transaction committed successfully.");
            } catch (Exception txEx) {
                con.rollback();
                System.out.println("Transaction failed, rolled back.");
                System.out.println("Error: " + txEx.getMessage());
            } finally {
                con.setAutoCommit(true);
            }
            ResultSet rsFinal = stmt.executeQuery("SELECT * FROM student ORDER BY id");
            System.out.println("ID | Name  | Age | Course");
            System.out.println("---|-------|-----|-------");
            while (rsFinal.next()) {
                System.out.printf("%-2d | %-5s | %-3d | %s%n",
                    rsFinal.getInt("id"),
                    rsFinal.getString("name"),
                    rsFinal.getInt("age"),
                    rsFinal.getString("course")
                );
            }

            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}