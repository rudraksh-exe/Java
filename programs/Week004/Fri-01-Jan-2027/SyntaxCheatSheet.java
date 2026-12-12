// Syntax cheat sheet 4.5 (Fri 01 Jan 2027): JDBC: driver, connection, Statement, ResultSet.
// Only syntax shown in the video segments of the day: Telusko 26:12:28–27:25:00.
// Needs PostgreSQL running and its JDBC driver jar added to the project.
// Create the table first in psql: CREATE TABLE student (id INT PRIMARY KEY, name VARCHAR(50), age INT, city VARCHAR(50));
import java.sql.*;
import java.util.Scanner;

class SyntaxCheatSheet4_5
{
    public static void main(String[] args) throws Exception
    {
        Class.forName("org.postgresql.Driver");            // load the driver class; the video's MySQL one is com.mysql.cj.jdbc.Driver
        String url = "jdbc:postgresql://localhost:5432/college";   // the video's MySQL form: jdbc:mysql://localhost:3306/college
        Connection connection = DriverManager.getConnection(url, "postgres", "your password");
        statementDemo(connection);
        resultSetDemo(connection);
        connection.close();                                // last step: close the connection
    }

    // 1. Statement and executeUpdate for insert, update, delete (around 27:13:00)
    static void statementDemo(Connection connection) throws Exception
    {
        Statement statement = connection.createStatement();
        statement.executeUpdate("delete from student");    // empties the table so the demo can run again
        int rows = statement.executeUpdate("insert into student values (1, 'Navin', 21, 'Pune')");   // returns rows affected
        System.out.println(rows + " row inserted");
        rows = statement.executeUpdate("update student set age = 22 where id = 1");
        System.out.println(rows + " row updated");
        statement.close();
    }

    // 2. executeQuery and ResultSet (around 27:25:00)
    static void resultSetDemo(Connection connection) throws Exception
    {
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery("select * from student");   // the rows come back in a ResultSet
        while (resultSet.next())                           // moves to the next row; false after the last one
            System.out.println(resultSet.getInt(1) + " " + resultSet.getString("name") + " " + resultSet.getInt("age"));   // by column number or column name
        resultSet.close();
        statement.close();
    }
}
