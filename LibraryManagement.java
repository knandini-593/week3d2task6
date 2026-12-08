
import java.sql.*;
import java.util.Scanner;

public class LibraryManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/library_db";
        String user = "root", pass ="root";

        try {
            Connection con = DriverManager.getConnection(url, user, pass);
            System.out.println("Database Connected!");

            while (true) {
                System.out.println("\n1.Add  2.Display  3.Search  4.Update  5.Delete  6.Available  0.Exit");
                System.out.print("Enter Choice: ");
                int ch = sc.nextInt();
                sc.nextLine();

                if (ch == 0) break;
                PreparedStatement ps;
                ResultSet rs;

                switch (ch) {
                    case 1:
                        System.out.print("Book Name: ");
                        String name = sc.nextLine();
                        System.out.print("Author: ");
                        String author = sc.nextLine();
                        System.out.print("Price: ");
                        double price = sc.nextDouble();
                        System.out.print("Available Copies: ");
                        int copies = sc.nextInt();

                        ps = con.prepareStatement("INSERT INTO books(book_name,author,price,available_copies) VALUES(?,?,?,?)");
                        ps.setString(1, name);
                        ps.setString(2, author);
                        ps.setDouble(3, price);
                        ps.setInt(4, copies);
                        System.out.println(ps.executeUpdate() > 0 ? "Book Added!" : "Failed!");
                        ps.close();
                        break;

                    case 2:
                        String query = ch == 2 ? "SELECT * FROM books" :
                            "SELECT * FROM books WHERE available_copies>0";
                        rs = con.createStatement().executeQuery(query);
                        while (rs.next())
                            System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " +
                                rs.getString(3) + " " + rs.getDouble(4) + " " + rs.getInt(5));
                        rs.close();
                        break;

                    case 3:
                        System.out.print("Enter Book ID: ");
                        int id = sc.nextInt();
                        ps = con.prepareStatement("SELECT * FROM books WHERE book_id=?");
                        ps.setInt(1, id);
                        rs = ps.executeQuery();
                        if (rs.next())
                            System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " +
                                rs.getString(3) + " " + rs.getDouble(4) + " " + rs.getInt(5));
                        else System.out.println("Book Not Found!");
                        rs.close();
                        ps.close();
                        break;

                    case 4:
                        System.out.print("Book ID: ");
                        id = sc.nextInt();
                        System.out.print("New Price: ");
                        price = sc.nextDouble();
                        System.out.print("New Copies: ");
                        copies = sc.nextInt();
                        ps = con.prepareStatement("UPDATE books SET price=?,available_copies=? WHERE book_id=?");
                        ps.setDouble(1, price);
                        ps.setInt(2, copies);
                        ps.setInt(3, id);
                        System.out.println(ps.executeUpdate() > 0 ? "Book Updated!" : "Book Not Found!");
                        ps.close();
                        break;

                    case 5:
                        System.out.print("Book ID: ");
                        id = sc.nextInt();
                        ps = con.prepareStatement("DELETE FROM books WHERE book_id=?");
                        ps.setInt(1, id);
                        System.out.println(ps.executeUpdate() > 0 ? "Book Deleted!" : "Book Not Found!");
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
