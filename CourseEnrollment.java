
import java.sql.*;
import java.util.Scanner;

public class CourseEnrollment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/course_db";
        String user = "root", pass = "root";

        try {
            Connection con = DriverManager.getConnection(url, user, pass);
            System.out.println("Database Connected!");

            while (true) {
                System.out.println("\n1.Add  2.Display  3.Search  4.Update Payment  5.Delete  6.Pending Fees  0.Exit");
                System.out.print("Choice: ");
                int ch = sc.nextInt();
                sc.nextLine();
                if (ch == 0) break;

                PreparedStatement ps;
                ResultSet rs;

                switch (ch) {
                    case 1:
                        System.out.print("Student Name: ");
                        String name = sc.nextLine();
                        System.out.print("Email: ");
                        String email = sc.nextLine();
                        System.out.print("Course Name: ");
                        String course = sc.nextLine();
                        System.out.print("Course Fee: ");
                        double fee = sc.nextDouble();
                        System.out.print("Amount Paid: ");
                        double paid = sc.nextDouble();

                        if (fee < 0 || paid < 0 || paid > fee) {
                            System.out.println("Invalid Fee or Amount Paid!");
                            break;
                        }

                        ps = con.prepareStatement("INSERT INTO enrollments(student_name,email,course_name,course_fee,amount_paid,status) VALUES(?,?,?,?,?,?)");
                        ps.setString(1, name);
                        ps.setString(2, email);
                        ps.setString(3, course);
                        ps.setDouble(4, fee);
                        ps.setDouble(5, paid);
                        ps.setString(6, paid >= fee ? "Paid" : "Pending");
                        System.out.println(ps.executeUpdate() > 0 ? "Enrollment Added!" : "Failed!");
                        ps.close();
                        break;

                    case 2:
                        rs = con.createStatement().executeQuery("SELECT * FROM enrollments");
                        while (rs.next())
                            System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " +
                                rs.getString(3) + " " + rs.getString(4) + " " +
                                rs.getDouble(5) + " " + rs.getDouble(6) + " " + rs.getString(7));
                        rs.close();
                        break;

                    case 3:
                        System.out.print("Enter Email: ");
                        email = sc.nextLine();
                        ps = con.prepareStatement("SELECT * FROM enrollments WHERE email=?");
                        ps.setString(1, email);
                        rs = ps.executeQuery();
                        if (rs.next())
                            System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " +
                                rs.getString(4) + " Fee: " + rs.getDouble(5) +
                                " Paid: " + rs.getDouble(6) + " Status: " + rs.getString(7));
                        else System.out.println("Enrollment Not Found!");
                        rs.close();
                        ps.close();
                        break;

                    case 4:
                        System.out.print("Enrollment ID: ");
                        int id = sc.nextInt();
                        System.out.print("New Amount Paid: ");
                        paid = sc.nextDouble();
                        ps = con.prepareStatement("UPDATE enrollments SET amount_paid=?,status=IF(? >= course_fee,'Paid','Pending') WHERE enrollment_id=? AND ? >= 0 AND ? <= course_fee");
                        ps.setDouble(1, paid);
                        ps.setDouble(2, paid);
                        ps.setInt(3, id);
                        ps.setDouble(4, paid);
                        ps.setDouble(5, paid);
                        int rows = ps.executeUpdate();
                        System.out.println(rows > 0 ? "Payment Updated!" : "Invalid Amount or Enrollment Not Found!");
                        ps.close();
                        break;

                    case 5:
                        System.out.print("Enrollment ID: ");
                        id = sc.nextInt();
                        ps = con.prepareStatement("DELETE FROM enrollments WHERE enrollment_id=?");
                        ps.setInt(1, id);
                        System.out.println(ps.executeUpdate() > 0 ? "Enrollment Deleted!" : "Enrollment Not Found!");
                        ps.close();
                        break;

                    case 6:
                        rs = con.createStatement().executeQuery("SELECT * FROM enrollments WHERE amount_paid < course_fee");
                        while (rs.next())
                            System.out.println(rs.getString(2) + " " + rs.getString(3) +
                                " Pending: " + (rs.getDouble(5) - rs.getDouble(6)));
                        rs.close();
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }
            }
            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }
}
