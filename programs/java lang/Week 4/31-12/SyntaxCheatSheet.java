// Syntax cheat sheet 4.4 (Thu 31 Dec 2026): JDBC: execute, PreparedStatement, CRUD (continued), Adding New Table And Data Using Mockaroo, Calculating Min, Max & Average, Sum, Basics of Arithmetic Operators, Arithmetic Operators (ROUND), Alias, Coalesce, NULLIF, Timestamps And Dates Course, Adding And Subtracting With Dates, Extracting Fields From Timestamp, Age Function, What Are Primary Keys, Understanding Primary Keys, Adding Primary Key, Unique Constraints, Check Constraints, How to Delete Records, How to Update Records, On Conflict Do Nothing, Upsert, What Is A Relationship/Foreign Keys, Adding Relationship Between Tables, Updating Foreign Keys Columns.
// Only syntax shown in the video segments of the day: Telusko: Complete Java Development: Spring Boot, Microservices, Spring AI from 27:58:26 to 28:39:36; freeCodeCamp: Learn PostgreSQL Tutorial - Full Course for Beginners from 1:52:08 to 3:29:30.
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
        executeDemo(connection);
        preparedStatementDemo(connection);
        connection.close();                                // last step: close the connection
    }

    // 1. execute(): true when the SQL gives back rows (around 27:38:00)
    static void executeDemo(Connection connection) throws Exception
    {
        Statement statement = connection.createStatement();
        boolean status = statement.execute("select * from student");
        System.out.println(status);                        // true for select, false for insert, update, delete
        statement.close();
    }

    // 2. PreparedStatement with ? placeholders (around 28:02:40)
    static void preparedStatementDemo(Connection connection) throws Exception
    {
        PreparedStatement insert = connection.prepareStatement("insert into student values (?, ?, ?, ?)");
        insert.setInt(1, 2);                               // placeholder number, value
        insert.setString(2, "Laxmi");
        insert.setInt(3, 20);
        insert.setString(4, "Thane");
        System.out.println(insert.executeUpdate() + " row inserted");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the id to search: ");
        int id = sc.nextInt();
        PreparedStatement select = connection.prepareStatement("select * from student where id = ?");
        select.setInt(1, id);
        ResultSet resultSet = select.executeQuery();
        if (resultSet.next())
            System.out.println(resultSet.getInt(1) + " " + resultSet.getString(2) + " " + resultSet.getInt(3) + " " + resultSet.getString(4));
        else
            System.out.println("There is no record with id " + id);
        PreparedStatement delete = connection.prepareStatement("delete from student where id = ?");
        delete.setInt(1, id);
        System.out.println(delete.executeUpdate() + " row deleted");
        resultSet.close();
        insert.close();
        select.close();
        delete.close();
    }
}
