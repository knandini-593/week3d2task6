
import java.sql.*;
import java.util.Scanner;

public class BankManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/bank_db";
        String user = "root", pass = "root";

        try {
            Connection con = DriverManager.getConnection(url, user, pass);
            System.out.println("Database Connected!");

            while (true) {
                System.out.println("\n1.Create  2.Display  3.Search  4.Deposit  5.Withdraw  0.Exit");
                System.out.print("Choice: ");
                int ch = sc.nextInt();
                sc.nextLine();
                if (ch == 0) break;

                PreparedStatement ps;
                ResultSet rs;

                switch (ch) {
                    case 1:
                        System.out.print("Account Holder: ");
                        String name = sc.nextLine();
                        System.out.print("Account Number: ");
                        String number = sc.nextLine();
                        System.out.print("Initial Balance: ");
                        double balance = sc.nextDouble();
                        if (balance < 0) {
                            System.out.println("Invalid Balance!");
                            break;
                        }
                        ps = con.prepareStatement("INSERT INTO accounts(account_holder,account_number,balance) VALUES(?,?,?)");
                        ps.setString(1, name);
                        ps.setString(2, number);
                        ps.setDouble(3, balance);
                        System.out.println(ps.executeUpdate() > 0 ? "Account Created!" : "Failed!");
                        ps.close();
                        break;

                    case 2:
                        rs = con.createStatement().executeQuery("SELECT * FROM accounts");
                        while (rs.next())
                            System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " +
                                rs.getString(3) + " " + rs.getBigDecimal(4));
                        rs.close();
                        break;

                    case 3:
                        System.out.print("Account Number: ");
                        number = sc.nextLine();
                        ps = con.prepareStatement("SELECT * FROM accounts WHERE account_number=?");
                        ps.setString(1, number);
                        rs = ps.executeQuery();
                        if (rs.next())
                            System.out.println(rs.getString(2) + " " + rs.getString(3) +
                                " Balance: " + rs.getBigDecimal(4));
                        else System.out.println("Account Not Found!");
                        rs.close();
                        ps.close();
                        break;

                    case 4:
                    case 5:
                        System.out.print("Account Number: ");
                        number = sc.nextLine();
                        System.out.print("Amount: ");
                        double amount = sc.nextDouble();
                        if (amount <= 0) {
                            System.out.println("Enter a valid amount!");
                            break;
                        }
                        String sql = ch == 4 ?
                            "UPDATE accounts SET balance=balance+? WHERE account_number=?" :
                            "UPDATE accounts SET balance=balance-? WHERE account_number=? AND balance>=?";
                        ps = con.prepareStatement(sql);
                        ps.setDouble(1, amount);
                        ps.setString(2, number);
                        if (ch == 5) ps.setDouble(3, amount);
                        int rows = ps.executeUpdate();
                        if (rows > 0)
                            System.out.println(ch == 4 ? "Amount Deposited!" : "Amount Withdrawn!");
                        else
                            System.out.println(ch == 5 ? "Account Not Found or Insufficient Balance!" : "Account Not Found!");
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
