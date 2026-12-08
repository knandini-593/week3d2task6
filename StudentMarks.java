
import java.util.HashMap;

class StudentMarks {
    public static void main(String[] args) {
        HashMap<String, Integer> marks = new HashMap<>();

        marks.put("Nandini", 90);
        marks.put("Priya", 75);
        marks.put("Rahul", 85);
        marks.put("Kiran", 60);

        marks.put("Priya", 80);

        String search = "Nandini";

        if (marks.containsKey(search))
            System.out.println(search + " Marks: " + marks.get(search));

        int highest = -1;
        String topper = "";
        int total = 0;

        for (String name : marks.keySet()) {
            int m = marks.get(name);
            total += m;

            if (m > highest) {
                highest = m;
                topper = name;
            }
        }

        System.out.println("Highest Marks: " + topper + " " + highest);
        System.out.println("Average Marks: " + (double) total / marks.size());

        System.out.println("Students Passed:");
        for (String name : marks.keySet()) {
            if (marks.get(name) >= 40)
                System.out.println(name + " " + marks.get(name));
        }
    }
}
