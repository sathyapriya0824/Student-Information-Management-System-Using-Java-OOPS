import java.util.*;

class Students {
    String name;
    String department;
    String id;
    int age;
    long rollNo;
    String year;

    Students(String a, String b, String c, int d, long e, String g) {
        name = a;
        department = b;
        id = c;
        age = d;
        rollNo = e;
        year = g;
    }

    void displayStudentsInformation() {
        System.out.println("\nStudent Details:");
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("ID: " + id);
        System.out.println("Age: " + age);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Studying Year: " + year);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Enter the student's name: ");
        String a = s.nextLine();

        System.out.print("Enter the department: ");
        String b = s.nextLine();

        System.out.print("Enter the student ID: ");
        String c = s.nextLine();

        System.out.print("Enter the age: ");
        int d = s.nextInt();

        System.out.print("Enter the roll number: ");
        long e = s.nextLong();
        s.nextLine(); // consume leftover newline

        System.out.print("Enter the student's study year: ");
        String g = s.nextLine();

        Students s1 = new Students(a, b, c, d, e, g);
        s1.displayStudentsInformation();

        s.close();
    }
}