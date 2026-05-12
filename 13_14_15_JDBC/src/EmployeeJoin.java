import java.sql.*;

public class EmployeeJoin {

    public static void main(String[] args) {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con =
                    DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/college",
                    "root",
                    "1414");

            String query =
                    "select e.name, e.salary, d.dept_name " +
                    "from employee e " +
                    "inner join department d " +
                    "on e.dept_id = d.dept_id";

            Statement st =
                    con.createStatement();

            ResultSet rs =
                    st.executeQuery(query);

            System.out.println(
                    "\nName\tSalary\tDepartment");

            while(rs.next()) {

                System.out.println(
                        rs.getString(1) + "\t" +
                        rs.getDouble(2) + "\t" +
                        rs.getString(3));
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