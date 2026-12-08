
import java.sql.*;
import java.util.Scanner;

public class HospitalManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/hospital_db";
        String user = "root", pass ="root";

        try {
            Connection con = DriverManager.getConnection(url, user, pass);
            System.out.println("Database Connected!");

            while (true) {
                System.out.println("\n1.Register  2.Display  3.Search  4.Update  5.Delete  6.Doctor Search  0.Exit");
                System.out.print("Choice: ");
                int ch = sc.nextInt();
                sc.nextLine();
                if (ch == 0) break;

                PreparedStatement ps;
                ResultSet rs;

                switch (ch) {
                    case 1:
                        System.out.print("Patient Name: ");
                        String name = sc.nextLine();
                        System.out.print("Age: ");
                        int age = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Disease: ");
                        String disease = sc.nextLine();
                        System.out.print("Doctor Name: ");
                        String doctor = sc.nextLine();
                        System.out.print("Consultation Fee: ");
                        double fee = sc.nextDouble();

                        ps = con.prepareStatement("INSERT INTO patients(patient_name,age,disease,doctor_name,consultation_fee) VALUES(?,?,?,?,?)");
                        ps.setString(1, name);
                        ps.setInt(2, age);
                        ps.setString(3, disease);
                        ps.setString(4, doctor);
                        ps.setDouble(5, fee);
                        System.out.println(ps.executeUpdate() > 0 ? "Patient Registered!" : "Failed!");
                        ps.close();
                        break;

                    case 2:
                        rs = con.createStatement().executeQuery("SELECT * FROM patients");
                        while (rs.next())
                            System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " +
                                rs.getInt(3) + " " + rs.getString(4) + " " +
                                rs.getString(5) + " " + rs.getDouble(6));
                        rs.close();
                        break;

                    case 3:
                        System.out.print("Patient ID: ");
                        int id = sc.nextInt();
                        ps = con.prepareStatement("SELECT * FROM patients WHERE patient_id=?");
                        ps.setInt(1, id);
                        rs = ps.executeQuery();
                        if (rs.next())
                            System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " +
                                rs.getInt(3) + " " + rs.getString(4) + " " +
                                rs.getString(5) + " " + rs.getDouble(6));
                        else System.out.println("Patient Not Found!");
                        rs.close();
                        ps.close();
                        break;

                    case 4:
                        System.out.print("Patient ID: ");
                        id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("New Doctor Name: ");
                        doctor = sc.nextLine();
                        System.out.print("New Consultation Fee: ");
                        fee = sc.nextDouble();
                        ps = con.prepareStatement("UPDATE patients SET doctor_name=?,consultation_fee=? WHERE patient_id=?");
                        ps.setString(1, doctor);
                        ps.setDouble(2, fee);
                        ps.setInt(3, id);
                        System.out.println(ps.executeUpdate() > 0 ? "Patient Updated!" : "Patient Not Found!");
                        ps.close();
                        break;

                    case 5:
                        System.out.print("Patient ID: ");
                        id = sc.nextInt();
                        ps = con.prepareStatement("DELETE FROM patients WHERE patient_id=?");
                        ps.setInt(1, id);
                        System.out.println(ps.executeUpdate() > 0 ? "Patient Deleted!" : "Patient Not Found!");
                        ps.close();
                        break;

                    case 6:
                        System.out.print("Enter Doctor Name: ");
                        doctor = sc.nextLine();
                        ps = con.prepareStatement("SELECT * FROM patients WHERE doctor_name=?");
                        ps.setString(1, doctor);
                        rs = ps.executeQuery();
                        while (rs.next())
                            System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " +
                                rs.getString(4) + " " + rs.getString(5));
                        rs.close();
                        ps.close();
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
