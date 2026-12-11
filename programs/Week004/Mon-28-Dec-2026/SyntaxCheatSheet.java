// Syntax cheat sheet 4.1 (Mon 28 Dec 2026): JDBC with Statement, PreparedStatement and ResultSet.
// Only syntax shown in the JDBC part of the Telusko video (26:12:28 to 28:39:36). Needs PostgreSQL running and its JDBC driver jar added to the project.
// Create the table first in psql: CREATE TABLE student (id INT PRIMARY KEY, name VARCHAR(50), age INT, city VARCHAR(50));
import java.sql.*;
import java.util.Scanner;

class SyntaxCheatSheet4_1
{
    public static void main(String[] args) throws Exception
    {
        Class.forName("org.postgresql.Driver");            // load the driver class; the video's MySQL one is com.mysql.cj.jdbc.Driver
        String url = "jdbc:postgresql://localhost:5432/college";   // the video's MySQL form: jdbc:mysql://localhost:3306/college
        Connection connection = DriverManager.getConnection(url, "postgres", "your password");
        statementDemo(connection);
        resultSetDemo(connection);
        executeDemo(connection);
        preparedStatementDemo(connection);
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

    // 4. PreparedStatement with ? placeholders (around 28:02:40)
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
