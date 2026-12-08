
import java.util.HashSet;

class ExamParticipants {
    public static void main(String[] args) {
        HashSet<Integer> students = new HashSet<>();

        students.add(101);
        students.add(102);
        students.add(103);
        students.add(101);

        System.out.println("Registered Students:");
        for (int id : students)
            System.out.println(id);

        int searchId = 102;

        if (students.contains(searchId))
            System.out.println("Student Registered");
        else
            System.out.println("Student Not Registered");

        students.remove(103);

        System.out.println("Total Participants: " + students.size());
    }
}
