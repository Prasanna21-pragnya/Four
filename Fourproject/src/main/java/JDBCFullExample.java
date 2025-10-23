import java.sql.*;

public class JDBCFullExample {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";   // your MySQL username
        String password = "Prasanna2005";  // your MySQL password

        try {
            // Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to database
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Database connected successfully!");

            // INSERT operation
            String insertSQL = "INSERT INTO students (id, name, age) VALUES (?, ?, ?)";
            PreparedStatement psInsert = con.prepareStatement(insertSQL);
            psInsert.setInt(1, 3);
            psInsert.setString(2, "Prasanna");
            psInsert.setInt(3, 21);
            psInsert.executeUpdate();
            System.out.println("Record inserted successfully!");

            // UPDATE operation
            String updateSQL = "UPDATE students SET age = ? WHERE id = ?";
            PreparedStatement psUpdate = con.prepareStatement(updateSQL);
            psUpdate.setInt(1, 22);
            psUpdate.setInt(2, 1);
            psUpdate.executeUpdate();
            System.out.println("Record updated successfully!");

            // DELETE operation
            String deleteSQL = "DELETE FROM students WHERE id = ?";
            PreparedStatement psDelete = con.prepareStatement(deleteSQL);
            psDelete.setInt(1, 1);
            psDelete.executeUpdate();
            System.out.println("Record deleted successfully!");

            // Close connection
            con.close();
            System.out.println("Connection closed.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}