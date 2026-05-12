

import java.sql.*;
import java.util.Scanner;

public class UpdateEmployee {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con =
                    DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/college",
                    "root",
                    "1414");

            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();

            System.out.print("Enter New Salary: ");
            double salary = sc.nextDouble();

            String query =
                    "update employee set salary=? where id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if(rows > 0) {

                System.out.println(
                        "Record updated successfully");

            } else {

                System.out.println(
                        "Employee not found");
            }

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