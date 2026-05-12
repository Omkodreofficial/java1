

import java.sql.*;
import java.util.Scanner;

public class InsertEmployee {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/college",
                    "root",
                    "1414");

            System.out.print("Enter ID: ");
            int id = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Salary: ");
            double salary = sc.nextDouble();

            System.out.print("Enter Department ID: ");
            int deptId = sc.nextInt();

            String query =
                    "insert into employee values(?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setDouble(3, salary);
            ps.setInt(4, deptId);

            int rows = ps.executeUpdate();

            System.out.println(
                    rows + " record inserted successfully");

            con.close();

        } catch(Exception e) {

            System.out.println(e);
        }
    }
}

// CREATE DATABASE college;

// USE college;

// CREATE TABLE employee(
//     id INT PRIMARY KEY,
//     name VARCHAR(50),
//     salary DOUBLE,
//     dept_id INT
// );

// CREATE TABLE department(
//     dept_id INT PRIMARY KEY,
//     dept_name VARCHAR(50)
// );

// INSERT INTO department VALUES
// (1,'IT'),
// (2,'HR'),
// (3,'Sales');
// INSERT INTO department VALUES
// (1,'IT'),
// (2,'HR'),
// (3,'Sales');

// INSERT INTO employee VALUES
// (1,'Om',50000,1),
// (2,'Rahul',45000,2),
// (3,'Amit',60000,3);

// javac -cp ".:lib/*" src/InsertDemo.java
//  javac -cp "lib/*" src\*.java
// java -cp ".:lib/*:src" InsertDemo
//Ctrl+shift+p    Java: Configure Classpath