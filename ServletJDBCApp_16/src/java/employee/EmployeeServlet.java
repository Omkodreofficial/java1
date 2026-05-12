package employee;

import java.io.IOException;
import java.io.PrintWriter;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


public class EmployeeServlet extends HttpServlet {

    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out =
                response.getWriter();

        try {

            Class.forName(
                    "com.mysql.cj.jdbc.Driver");

            Connection con =
                    DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/college1",
                    "root",
                    "1414");

            Statement st =
                    con.createStatement();

            ResultSet rs =
                    st.executeQuery(
                    "select * from employee");

            out.println("<html><body>");

            out.println(
                    "<h2>Employee Details</h2>");

            out.println(
                    "<table border='1'>");

            out.println(
                    "<tr>" +
                    "<th>ID</th>" +
                    "<th>Name</th>" +
                    "<th>Salary</th>" +
                    "</tr>");

            while(rs.next()) {

                out.println(
                        "<tr>" +

                        "<td>" +
                        rs.getInt("id") +
                        "</td>" +

                        "<td>" +
                        rs.getString("name") +
                        "</td>" +

                        "<td>" +
                        rs.getDouble("salary") +
                        "</td>" +

                        "</tr>");
            }

            out.println("</table>");

            out.println("</body></html>");

            con.close();

        }
        catch(Exception e) {

            out.println(e);
        }
    }
}

//CREATE DATABASE college1;
//
//USE college1;
//
//CREATE TABLE employee(
//    id INT PRIMARY KEY,
//    name VARCHAR(50) NOT NULL,
//    salary DOUBLE NOT NULL
//);
//
//INSERT INTO employee VALUES
//(1,'Om',50000),
//(2,'Rahul',45000),
//(3,'Amit',60000),
//(4,'Rohan',55000),
//(5,'Priya',48000),
//(6,'Neha',52000),
//(7,'Karan',47000),
//(8,'Anjali',58000),
//(9,'Vikas',53000),
//(10,'Sneha',49000),
//(11,'Arjun',61000);
//
//SELECT * FROM employee;