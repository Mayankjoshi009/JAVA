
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
        return roll + "," + getName() + "," + getAge()
               + "," + branch + "," + marks;
    }
}

public class Student_Management {

    static void addStudent(Scanner sc) throws IOException {
        System.out.print("Enter roll: ");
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

        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }

        br.close();
    }

    static void search(Scanner sc) throws IOException {
        System.out.print("Enter roll to search: ");
        String roll = sc.next();

        File f = new File("students.txt");

        if (!f.exists()) {
            System.out.println("No records found");
            return;
        }

        BufferedReader br = new BufferedReader(new FileReader(f));
        String line;
        boolean found = false;

        while ((line = br.readLine()) != null) {
            String p[] = line.split(",");

            if (p[0].equals(roll)) 
            {
                System.out.println("Record Found: " + line);
                found = true;
            }
        }

        br.close();

        if (!found)
            System.out.println("Student not found");
    }

    public static void main(String args[]) throws IOException {
        Scanner sc = new Scanner(System.in);
        int ch = 0;

        while (ch != 4) {
            System.out.println("\n1. Add Student");
            System.out.println("2. View All");
            System.out.println("3. Search Student");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            ch = sc.nextInt();

            if (ch == 1)
                addStudent(sc);
            else if (ch == 2)
                viewAll();
            else if (ch == 3)
                search(sc);
            else if (ch == 4)
                System.out.println("Thank You");
            else
                System.out.println("Wrong Choice");
        }

        sc.close();
    }
    
}
