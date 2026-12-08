
import java.sql.*;
import java.util.Scanner;

public class ProductDelete {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/inventory_db";
        String user = "root";
        String pass = "root";

        try {
            Connection con = DriverManager.getConnection(url, user, pass);
            System.out.println("Database Connected!");

            System.out.print("Enter Product ID: ");
            int id = sc.nextInt();

            String sql = "DELETE FROM products WHERE product_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();
            System.out.println("Affected Rows: " + rows);
            System.out.println(rows > 0 ? "Product Deleted!" : "Product Not Found!");

            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM products");
            System.out.println("\nRemaining Products:");
            while (rs.next()) {
                System.out.println(rs.getInt("product_id") + " " +
                    rs.getString("product_name") + " " +
                    rs.getString("category") + " " +
                    rs.getDouble("price") + " " +
                    rs.getInt("quantity"));
            }

            rs.close();
            ps.close();
            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }
}
