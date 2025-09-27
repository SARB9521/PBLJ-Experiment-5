import java.io.*;
import java.util.Scanner;

class Student implements Serializable {
    private static final long serialVersionUID = 1L;
    int studentID;
    String name;
    String grade;

    Student(int studentID, String name, String grade) {
        this.studentID = studentID;
        this.name = name;
        this.grade = grade;
    }

    public void display() {
        System.out.println("Student ID: " + studentID);
        System.out.println("Name: " + name);
        System.out.println("Grade: " + grade);
    }
}

public class StudentSerialization {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            // Take student details
            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();
            sc.nextLine(); // consume newline
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Grade: ");
            String grade = sc.nextLine();

            // Create Student object
            Student s = new Student(id, name, grade);

            // Serialization
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("student.dat"));
            out.writeObject(s);
            out.close();
            System.out.println("✅ Student object serialized and saved to student.dat");

            // Deserialization
            ObjectInputStream in = new ObjectInputStream(new FileInputStream("student.dat"));
            Student deserialized = (Student) in.readObject();
            in.close();

            System.out.println("\n✅ Student object deserialized:");
            deserialized.display();

        } catch (Exception e) {
            e.printStackTrace();
        }
        sc.close();
    }
}
