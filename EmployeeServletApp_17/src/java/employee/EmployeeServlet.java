package employee;

import java.io.*;
import java.sql.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;

public class EmployeeServlet extends HttpServlet {

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out =
                response.getWriter();

        try {

            // JDBC Driver
            Class.forName(
                    "com.mysql.cj.jdbc.Driver");


            // DATABASE CONNECTION
            Connection con =
                    DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/employee_db",
                    "root",
                    "1414");


            Statement st =
                    con.createStatement();


            ResultSet rs =
                    st.executeQuery(
                    "select * from employee");


            out.println("<h2>Employee Details</h2>");

            out.println(
                    "<table border='1'>");

            out.println(
                    "<tr>" +

                    "<th>ID</th>" +

                    "<th>Name</th>" +

                    "<th>Department</th>" +

                    "<th>Salary</th>" +

                    "</tr>");


            while(rs.next()) {

                out.println(
                        "<tr>" +

                        "<td>" +
                        rs.getInt("emp_id") +
                        "</td>" +

                        "<td>" +
                        rs.getString("emp_name") +
                        "</td>" +

                        "<td>" +
                        rs.getString("department") +
                        "</td>" +

                        "<td>" +
                        rs.getDouble("salary") +
                        "</td>" +

                        "</tr>");
            }

            out.println("</table>");

            con.close();

        }
        catch(Exception e) {

            out.println(e);
        }
    }
}

//CREATE DATABASE employee_db;
//
//USE employee_db;
//
//CREATE TABLE employee(
//    emp_id INT PRIMARY KEY,
//    emp_name VARCHAR(50),
//    department VARCHAR(50),
//    salary DOUBLE
//);
//
//INSERT INTO employee VALUES
//(101,'Om','IT',50000),
//(102,'Rahul','HR',45000),
//(103,'Amit','Sales',60000),
//(104,'Rohan','Marketing',55000),
//(105,'Priya','Finance',48000);