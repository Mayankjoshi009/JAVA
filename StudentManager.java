import java.io.*;
import java.util.Scanner;

class Person {
    private String name;
    private int age;

    Person(String n, int a) {
        name = n;
        age = a;
    }

    String getName() {
        return name;
    }

    int getAge() {
        return age;
    }
}

class Student extends Person {
    private int roll;
    private String branch;
    private double marks;

    Student(int r, String n, int a, String b, double m) {
        super(n, a);
        roll = r;
        branch = b;
        marks = m;
    }

    int getRoll() {
        return roll;
    }

    String getBranch() {
        return branch;
    }

    double getMarks() {
        return marks;
    }

    String toLine() {
        return roll + "," + getName() + "," + getAge() + "," + branch + "," + marks;
    }
}

public class StudentManager {
    static void addStudent(Scanner sc) throws IOException {
        System.out.print("Enter roll no: ");
        int roll = sc.nextInt();
        System.out.print("Enter name: ");
        String name = sc.next();
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        System.out.print("Enter branch: ");
        String branch = sc.next();
        System.out.print("Enter marks: ");
        double marks = sc.nextDouble();

        Student s = new Student(roll, name, age, branch, marks);
        FileWriter fw = new FileWriter("students.txt", true);
        fw.write(s.toLine() + "\n");
        fw.close();
        System.out.println("Record saved");
    }

    static void viewAll() throws IOException {
        File f = new File("students.txt");
        if (!f.exists()) {
            System.out.println("No records found");
            return;
        }
        BufferedReader br = new BufferedReader(new FileReader(f));
        String line;
        System.out.println("Roll | Name | Age | Branch | Marks");
        while ((line = br.readLine()) != null) {
            String[] p = line.split(",");
            System.out.println(p[0] + " | " + p[1] + " | " + p[2] + " | " + p[3] + " | " + p[4]);
        }
        br.close();
    }

    static void search(Scanner sc) throws IOException {
        System.out.print("Enter roll no to search: ");
        String roll = sc.next();
        BufferedReader br = new BufferedReader(new FileReader("students.txt"));
        String line;
        boolean found = false;
        while ((line = br.readLine()) != null) {
            String[] p = line.split(",");
            if (p[0].equals(roll)) {
                System.out.println("Found: " + p[1] + ", " + p[3] + ", marks " + p[4]);
                found = true;
            }
        }
        br.close();
        if (!found) {
            System.out.println("Student not found");
        }
    }

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        int choice = 0;
        while (choice != 4) {
            System.out.println("\n1. Add student");
            System.out.println("2. View all students");
            System.out.println("3. Search student");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            if (choice == 1) {
                addStudent(sc);
            } else if (choice == 2) {
                viewAll();
            } else if (choice == 3) {
                search(sc);
            } else if (choice == 4) {
                System.out.println("Thank you");
            } else {
                System.out.println("Wrong choice");
            }
        }
    }
}