// Syntax cheat sheet 4.4 (Thu 31 Dec 2026): Select From, Order By, Distinct, Where Clause and AND, Comparison Operators, Limit, Offset & Fetch, IN, Between, Like And iLike, Group By, Group By Having, JDBC: driver, connection, Statement, ResultSet, JDBC: execute, PreparedStatement, CRUD.
// Only syntax shown in the video segments of the day: freeCodeCamp 1:12:28–1:52:00; Telusko 26:12:28–28:09:13.
// Needs PostgreSQL running and its JDBC driver jar added to the project.
// Create the table first in psql: CREATE TABLE student (id INT PRIMARY KEY, name VARCHAR(50), marks INT);
import java.sql.*;
import java.util.Scanner;

class SyntaxCheatSheet4_4
{
    public static void main(String[] args) throws Exception
    {
        Class.forName("org.postgresql.Driver");            // load the driver class; the video's MySQL one is com.mysql.cj.jdbc.Driver
        String url = "jdbc:postgresql://localhost:5432/college";   // the video's MySQL form: jdbc:mysql://localhost:3306/college
        Connection connection = DriverManager.getConnection(url, "postgres", "your password");
        statementDemo(connection);
        resultSetDemo(connection);
        executeDemo(connection);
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

    // 3. execute(): true when the SQL gives back rows (around 27:38:00)
    static void executeDemo(Connection connection) throws Exception
    {
        Statement statement = connection.createStatement();
        boolean status = statement.execute("select * from student");
        System.out.println(status);                        // true for select, false for insert, update, delete
        statement.close();
    }
}
