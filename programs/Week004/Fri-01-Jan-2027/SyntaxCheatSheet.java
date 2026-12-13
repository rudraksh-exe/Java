// Syntax cheat sheet 4.5 (Fri 01 Jan 2027): JDBC: execute, PreparedStatement, CRUD (continued), Adding New Table And Data Using Mockaroo, Calculating Min, Max & Average, Sum, Basics of Arithmetic Operators, Arithmetic Operators (ROUND), Alias, Coalesce, NULLIF, Timestamps And Dates Course, Adding And Subtracting With Dates, Extracting Fields From Timestamp, Age Function, What Are Primary Keys, Understanding Primary Keys, Adding Primary Key, Unique Constraints, Check Constraints, How to Delete Records, How to Update Records, On Conflict Do Nothing, Upsert, What Is A Relationship/Foreign Keys, Adding Relationship Between Tables, Updating Foreign Keys Columns, Inner Joins.
// Only syntax shown in the video segments of the day: Telusko 28:09:13–28:39:36; freeCodeCamp 1:52:08–3:35:17.
// Needs PostgreSQL running and its JDBC driver jar added to the project.
// Create the table first in psql: CREATE TABLE student (id INT PRIMARY KEY, name VARCHAR(50), marks INT);
import java.sql.*;
import java.util.Scanner;

class SyntaxCheatSheet4_5
{
    public static void main(String[] args) throws Exception
    {
        Class.forName("org.postgresql.Driver");            // load the driver class; the video's MySQL one is com.mysql.cj.jdbc.Driver
        String url = "jdbc:postgresql://localhost:5432/college";   // the video's MySQL form: jdbc:mysql://localhost:3306/college
        Connection connection = DriverManager.getConnection(url, "postgres", "your password");
        preparedStatementDemo(connection);
        connection.close();                                // last step: close the connection
    }

    // 1. PreparedStatement with ? placeholders (around 28:02:40)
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
