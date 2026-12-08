
import java.util.HashSet;

class EmailManagement {
    public static void main(String[] args) {
        HashSet<String> emails = new HashSet<>();

        emails.add("nandini@gmail.com");
        emails.add("priya@gmail.com");
        emails.add("rahul@gmail.com");
        emails.add("nandini@gmail.com");

        System.out.println("All Unique Emails:");
        for (String email : emails)
            System.out.println(email);

        String search = "priya@gmail.com";

        if (emails.contains(search))
            System.out.println("Email Found");
        else
            System.out.println("Email Not Found");

        emails.remove("rahul@gmail.com");

        System.out.println("After Removing:");
        for (String email : emails)
            System.out.println(email);
    }
}
