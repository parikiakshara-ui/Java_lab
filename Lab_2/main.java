package Lab_2;

class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }
}

public class main {
    public static void main(String[] args) {

        Student s1 = new Student(101, "Akshara");
        Student s2 = new Student(102, "Navya");
        Student s3 = new Student(103, "Sruthi");

        s1.display();
        s2.display();
        s3.display();
    }
}