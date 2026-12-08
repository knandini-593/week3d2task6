
import java.util.ArrayList;

class Student {
    int id;
    String name, department;
    double marks;

    Student(int id, String name, String department, double marks) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.marks = marks;
    }

    void display() {
        System.out.println(id + " " + name + " " + department + " " + marks);
    }
}

class StudentManagement {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();

        list.add(new Student(1, "Nandini", "CSE", 85));
        list.add(new Student(2, "Priya", "ECE", 75));
        list.add(new Student(3, "Rahul", "CSE", 90));

        System.out.println("All Students:");
        for (Student s : list)
            s.display();

        int searchId = 2;
        for (Student s : list) {
            if (s.id == searchId) {
                System.out.println("Student Found:");
                s.display();
            }
        }

        for (Student s : list) {
            if (s.id == 2)
                s.marks = 88;
        }

        list.removeIf(s -> s.id == 1);

        System.out.println("Students scoring above 80:");
        for (Student s : list) {
            if (s.marks > 80)
                s.display();
        }

        System.out.println("Final Student Records:");
        for (Student s : list)
            s.display();
    }
}
