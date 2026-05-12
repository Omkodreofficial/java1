import java.util.Scanner;

class Exam {

    void calculateResult(int marks, int subjects) {

        try {

            if(marks < 0 || marks > 500) {

                throw new Exception("Invalid Marks");
            }

            int average = marks / subjects;

            System.out.println("Average Marks = " + average);

        }
        catch(ArithmeticException e) {

            System.out.println("Division By Zero Not Allowed");
        }
        catch(Exception e) {

            System.out.println(e.getMessage());
        }
    }
}

public class OnlineExamSystem_10 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Exam e = new Exam();

        System.out.print("Enter Total Marks: ");
        int marks = sc.nextInt();

        System.out.print("Enter Number Of Subjects: ");
        int subjects = sc.nextInt();

        e.calculateResult(marks, subjects);
    }
}