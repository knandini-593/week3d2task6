
import java.util.ArrayList;

class Product {
    String name;
    double price;
    int quantity;

    Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
}

class ShoppingCart {
    public static void main(String[] args) {
        ArrayList<Product> cart = new ArrayList<>();

        cart.add(new Product("Laptop", 50000, 1));
        cart.add(new Product("Mouse", 500, 2));
        cart.add(new Product("Keyboard", 1000, 1));

        cart.removeIf(p -> p.name.equals("Mouse"));

        for (Product p : cart) {
            if (p.name.equals("Laptop"))
                p.quantity = 2;
        }

        double total = 0;

        System.out.println("Shopping Cart:");
        for (Product p : cart) {
            double amount = p.price * p.quantity;
            total += amount;

            System.out.println(p.name + " " + p.price +
                    " x " + p.quantity + " = " + amount);
        }

        System.out.println("Total Cart Amount: " + total);
    }
}
