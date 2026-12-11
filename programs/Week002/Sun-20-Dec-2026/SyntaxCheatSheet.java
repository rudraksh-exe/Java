// Syntax cheat sheet: Sun 20 Dec 2026 (JDBC). Needs PostgreSQL running and the driver jar on the classpath.
// Run: java -cp .:postgresql-42.7.4.jar SyntaxCheatSheet
import java.sql.*;
import java.util.*;

public class SyntaxCheatSheet
{
    static final String URL = "jdbc:postgresql://localhost:5432/college";
    static final String USER = "postgres", PASS = "postgres";

    public static void main(String[] args) throws SQLException
    {
        try (Connection con = DriverManager.getConnection(URL, USER, PASS))   // 1. driver loads itself, connection opened
        {
            statementBasics(con);
            StudentDao dao = new StudentDao(con);
            dao.insert(new Student(0, "Asha", 88));
            dao.insert(new Student(0, "Ravi", 72));
            Student s = dao.findById(1);
            if (s != null) { dao.update(new Student(s.id(), s.name(), 95)); }
            dao.delete(2);
            dao.findAll().forEach(System.out::println);
            transactionDemo(con);
        }
    }

    // 2. Statement, execute, executeUpdate, executeQuery, ResultSet
    static void statementBasics(Connection con) throws SQLException
    {
        try (Statement st = con.createStatement())
        {
            st.execute("DROP TABLE IF EXISTS student");       // execute: any SQL, returns true if it gave a ResultSet
            st.execute("CREATE TABLE student(id SERIAL PRIMARY KEY, name VARCHAR(50), marks INT)");
            int rows = st.executeUpdate("INSERT INTO student(name, marks) VALUES ('Test', 50)");   // INSERT/UPDATE/DELETE: returns row count
            try (ResultSet rs = st.executeQuery("SELECT id, name, marks FROM student"))   // SELECT
            {
                while (rs.next()) System.out.println(rs.getInt("id") + " " + rs.getString("name") + " " + rs.getInt(3));   // by name or by column number
            }
            st.executeUpdate("DELETE FROM student");
            System.out.println("inserted rows=" + rows);
        }
    }

    // 3. Transaction: all or nothing
    static void transactionDemo(Connection con) throws SQLException
    {
        con.setAutoCommit(false);
        try (PreparedStatement ps = con.prepareStatement("UPDATE student SET marks = marks + ? WHERE id = ?"))
        {
            ps.setInt(1, 5); ps.setInt(2, 1); ps.executeUpdate();
            con.commit();                                     // save both changes
        }
        catch (SQLException e)
        {
            con.rollback();                                   // undo everything since last commit
        }
        finally
        {
            con.setAutoCommit(true);
        }
    }
}

record Student(int id, String name, int marks) { }

// 4. DAO: all SQL for one table in one class, using PreparedStatement (safe from SQL injection)
class StudentDao
{
    private final Connection con;
    StudentDao(Connection con) { this.con = con; }

    void insert(Student s) throws SQLException
    {
        try (PreparedStatement ps = con.prepareStatement("INSERT INTO student(name, marks) VALUES (?, ?)"))
        {
            ps.setString(1, s.name());                        // ? numbered from 1
            ps.setInt(2, s.marks());
            ps.executeUpdate();
        }
    }

    Student findById(int id) throws SQLException
    {
        try (PreparedStatement ps = con.prepareStatement("SELECT * FROM student WHERE id = ?"))
        {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery())
            {
                return rs.next() ? new Student(rs.getInt("id"), rs.getString("name"), rs.getInt("marks")) : null;
            }
        }
    }

    List<Student> findAll() throws SQLException
    {
        List<Student> list = new ArrayList<>();
        try (PreparedStatement ps = con.prepareStatement("SELECT * FROM student ORDER BY id"); ResultSet rs = ps.executeQuery())
        {
            while (rs.next()) list.add(new Student(rs.getInt("id"), rs.getString("name"), rs.getInt("marks")));
        }
        return list;
    }

    void update(Student s) throws SQLException
    {
        try (PreparedStatement ps = con.prepareStatement("UPDATE student SET name = ?, marks = ? WHERE id = ?"))
        {
            ps.setString(1, s.name()); ps.setInt(2, s.marks()); ps.setInt(3, s.id());
            ps.executeUpdate();
        }
    }

    void delete(int id) throws SQLException
    {
        try (PreparedStatement ps = con.prepareStatement("DELETE FROM student WHERE id = ?"))
        {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
