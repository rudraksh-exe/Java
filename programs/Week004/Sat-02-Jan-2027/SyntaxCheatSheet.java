// Syntax cheat sheet 4.6 (Sat 02 Jan 2027): JDBC: execute, PreparedStatement, CRUD, Adding New Table And Data Using Mockaroo, Calculating Min, Max & Average.
// Only syntax shown in the video segments of the day: Telusko 27:25:00–28:39:36; freeCodeCamp 1:52:08–1:59:48.
// Needs PostgreSQL running and its JDBC driver jar added to the project.
// Create the table first in psql: CREATE TABLE student (id INT PRIMARY KEY, name VARCHAR(50), age INT, city VARCHAR(50));
import java.sql.*;
import java.util.Scanner;

class SyntaxCheatSheet4_6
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
