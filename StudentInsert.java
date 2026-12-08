
import java.sql.*;
import java.util.Scanner;

public class StudentInsert {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/student_db";
        String username = "root";
        String password = "root";

        try {
            // Step 1: Establish database connection
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database connected successfully!");

            // Step 2: Prepare insert query
            String query = "INSERT INTO students(student_name, email, department, marks) VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);

            // Step 3: Insert 5 student records
            for (int i = 1; i <= 5; i++) {
                System.out.println("\nEnter Student " + i + " Details:");

                System.out.print("Name: ");
                String name = sc.nextLine();

                System.out.print("Email: ");
                String email = sc.nextLine();

                System.out.print("Department: ");
                String department = sc.nextLine();

                System.out.print("Marks: ");
                double marks = Double.parseDouble(sc.nextLine());

                // Step 4: Set values
                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, department);
                ps.setDouble(4, marks);

                // Step 5: Execute insert
                int result = ps.executeUpdate();

                if (result > 0) {
                    System.out.println("Student inserted successfully!");
                } else {
                    System.out.println("Student insertion failed!");
                }
            }

            // Step 6: Close connection
            ps.close();
            con.close();
            sc.close();

            System.out.println("\nAll student records inserted!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
