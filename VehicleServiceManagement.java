
import java.sql.*;
import java.util.Scanner;

public class VehicleServiceManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/vehicle_db";
        String user = "root", pass = "root";

        try {
            Connection con = DriverManager.getConnection(url, user, pass);
            System.out.println("Database Connected!");

            while (true) {
                System.out.println("\n1.Register  2.Display  3.Search  4.Update Status  5.Update Charge  6.Delete Completed  0.Exit");
                System.out.print("Choice: ");
                int ch = sc.nextInt();
                sc.nextLine();
                if (ch == 0) break;

                PreparedStatement ps;
                ResultSet rs;

                switch (ch) {
                    case 1:
                        System.out.print("Customer Name: ");
                        String name = sc.nextLine();
                        System.out.print("Vehicle Number: ");
                        String number = sc.nextLine();
                        System.out.print("Vehicle Model: ");
                        String model = sc.nextLine();
                        System.out.print("Service Type: ");
                        String type = sc.nextLine();
                        System.out.print("Service Charge: ");
                        double charge = sc.nextDouble();
                        sc.nextLine();
                        System.out.print("Service Status: ");
                        String status = sc.nextLine();

                        ps = con.prepareStatement("INSERT INTO vehicle_services(customer_name,vehicle_number,vehicle_model,service_type,service_charge,service_status) VALUES(?,?,?,?,?,?)");
                        ps.setString(1, name);
                        ps.setString(2, number);
                        ps.setString(3, model);
                        ps.setString(4, type);
                        ps.setDouble(5, charge);
                        ps.setString(6, status);
                        System.out.println(ps.executeUpdate() > 0 ? "Service Registered!" : "Failed!");
                        ps.close();
                        break;

                    case 2:
                        rs = con.createStatement().executeQuery("SELECT * FROM vehicle_services");
                        while (rs.next())
                            System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " +
                                rs.getString(3) + " " + rs.getString(4) + " " +
                                rs.getString(5) + " " + rs.getDouble(6) + " " + rs.getString(7));
                        rs.close();
                        break;

                    case 3:
                        System.out.print("Vehicle Number: ");
                        number = sc.nextLine();
                        ps = con.prepareStatement("SELECT * FROM vehicle_services WHERE vehicle_number=?");
                        ps.setString(1, number);
                        rs = ps.executeQuery();
                        if (rs.next())
                            System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " +
                                rs.getString(3) + " " + rs.getString(4) + " " +
                                rs.getString(5) + " " + rs.getDouble(6) + " " + rs.getString(7));
                        else System.out.println("Vehicle Not Found!");
                        rs.close();
                        ps.close();
                        break;

                    case 4:
                        System.out.print("Service ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("New Status: ");
                        status = sc.nextLine();
                        ps = con.prepareStatement("UPDATE vehicle_services SET service_status=? WHERE service_id=?");
                        ps.setString(1, status);
                        ps.setInt(2, id);
                        System.out.println(ps.executeUpdate() > 0 ? "Status Updated!" : "Service Not Found!");
                        ps.close();
                        break;

                    case 5:
                        System.out.print("Service ID: ");
                        id = sc.nextInt();
                        System.out.print("New Charge: ");
                        charge = sc.nextDouble();
                        ps = con.prepareStatement("UPDATE vehicle_services SET service_charge=? WHERE service_id=?");
                        ps.setDouble(1, charge);
                        ps.setInt(2, id);
                        System.out.println(ps.executeUpdate() > 0 ? "Charge Updated!" : "Service Not Found!");
                        ps.close();
                        break;

                    case 6:
                        ps = con.prepareStatement("DELETE FROM vehicle_services WHERE service_status=?");
                        ps.setString(1, "Completed");
                        System.out.println("Deleted Records: " + ps.executeUpdate());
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
