
import java.sql.*;

public class EmployeeDisplay {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/company_db";
        String user = "root";
        String pass = "root";

        try {
            Connection con = DriverManager.getConnection(url, user, pass);
            System.out.println("Database Connected!");

            String sql = "SELECT * FROM employees";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("\nID\tName\tDesignation\tDepartment\tSalary");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("employee_id") + "\t" +
                    rs.getString("employee_name") + "\t" +
                    rs.getString("designation") + "\t" +
                    rs.getString("department") + "\t" +
                    rs.getDouble("salary")
                );
            }

            rs.close();
            ps.close();
            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
