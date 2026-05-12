import java.util.Scanner;

class Student {
    String name;
    int rollNo;
    double marks1, marks2, marks3;

    Student(String name, int rollNo, double m1, double m2, double m3) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks1 = m1;
        this.marks2 = m2;
        this.marks3 = m3;
    }

    double calculatePercentage() {
        return (marks1 + marks2 + marks3) / 3;
    }

    String getGrade() {
        double per = calculatePercentage();

        if (per >= 80) return "A";
        else if (per >= 60) return "B";
        else if (per >= 40) return "C";
        else return "Fail";
    }

    void display() {
        System.out.println("\nStudent Details");
        System.out.println("Name : " + name);
        System.out.println("Roll No : " + rollNo);
        System.out.println("Percentage : " + calculatePercentage());
        System.out.println("Grade : " + getGrade());
    }
}

public class StudentManagement_1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();

        System.out.print("Enter 3 Marks: ");
        double m1 = sc.nextDouble();
        double m2 = sc.nextDouble();
        double m3 = sc.nextDouble();

        Student s = new Student(name, roll, m1, m2, m3);

        s.display();
    }
}