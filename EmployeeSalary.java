
import java.util.HashMap;

class EmployeeSalary {
    public static void main(String[] args) {
        HashMap<Integer, String> names = new HashMap<>();
        HashMap<Integer, Double> salaries = new HashMap<>();

        names.put(101, "Nandini");
        salaries.put(101, 60000.0);

        names.put(102, "Priya");
        salaries.put(102, 45000.0);

        names.put(103, "Rahul");
        salaries.put(103, 70000.0);

        int searchId = 101;

        if (names.containsKey(searchId)) {
            System.out.println("Employee: " + names.get(searchId));
            System.out.println("Salary: " + salaries.get(searchId));
        }

        salaries.put(101, 65000.0);

        names.remove(102);
        salaries.remove(102);

        System.out.println("Employees earning above 50000:");

        for (int id : salaries.keySet()) {
            if (salaries.get(id) > 50000) {
                System.out.println(id + " " +
                        names.get(id) + " " + salaries.get(id));
            }
        }
    }
}
