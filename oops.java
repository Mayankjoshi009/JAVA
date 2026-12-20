class Students {
    String name;
    int age;

    Students(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void printinfo() {
        System.out.println("Name: " + this.name);
        System.out.println("Age: " + this.age);
    }
}

public class oops {
    public static void main(String[] args) {
        Students s1 = new Students("Mayank", 20);
        s1.printinfo();
        Students s2 = new Students("Mamta", 20);
        s2.printinfo();
    }
}


