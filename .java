import java.sql.*;

public class EmployeeFetch {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/companydb";
        String user = "root";          // your MySQL username
        String password = "your_password";  // your MySQL password

        try {
            // Step 1: Load the MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Establish Connection
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Connected to the database successfully!");

            // Step 3: Create SQL Statement
            Statement stmt = con.createStatement();
            String query = "SELECT * FROM Employee";

            // Step 4: Execute Query and Fetch Result
            ResultSet rs = stmt.executeQuery(query);

            System.out.println("EmpID\tName\t\tSalary");
            System.out.println("----------------------------------");
            while (rs.next()) {
                int id = rs.getInt("EmpID");
                String name = rs.getString("Name");
                double salary = rs.getDouble("Salary");
                System.out.println(id + "\t" + name + "\t\t" + salary);
            }

            // Step 5: Close Resources
            rs.close();
            stmt.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
