import java.util.Scanner;

class Employee {

    int empId;
    String department;
    double salary;

    Employee(int id, String dept, double salary) {
        this.empId = id;
        this.department = dept;
        this.salary = salary;
    }

    double calculateBonus() {
        return salary * 0.10;
    }

    double netSalary() {
        return salary + calculateBonus();
    }

    void display() {

        System.out.println("\nEmployee Details");
        System.out.println("ID : " + empId);
        System.out.println("Department : " + department);
        System.out.println("Basic Salary : " + salary);
        System.out.println("Bonus : " + calculateBonus());
        System.out.println("Net Salary : " + netSalary());
    }
}

public class PayrollSystem_2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        System.out.print("Enter Salary: ");
        double sal = sc.nextDouble();

        Employee e = new Employee(id, dept, sal);

        e.display();
    }
}