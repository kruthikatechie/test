import java.sql.*;

public class Main {

    static String url = "jdbc:mysql://localhost:3306/studentdb?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    static String user = "root";
    static String pass = "1234";

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(url, user, pass);
    }

    public static void main(String[] args) {

        addStudent(101, "Kruthika M", "kruthika@gmail.com");

        getAllStudents();

        updateStudent(101, "kruthika.new@gmail.com");

        getStudentById(101);

        deleteStudent(101);

        getAllStudents();
    }

    public static void addStudent(int id, String name, String email) {
        String q = "INSERT INTO student VALUES (?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(q)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, email);

            ps.executeUpdate();
            System.out.println("Inserted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void getAllStudents() {
        String q = "SELECT * FROM student";

        try (Connection con = getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(q)) {

            System.out.println("\nAll Students:");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " " +
                        rs.getString("name") + " " +
                        rs.getString("email")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void getStudentById(int id) {
        String q = "SELECT * FROM student WHERE id=?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(q)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("\nStudent Found:");
                System.out.println(
                        rs.getInt("id") + " " +
                        rs.getString("name") + " " +
                        rs.getString("email")
                );
            } else {
                System.out.println("Not Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void updateStudent(int id, String newEmail) {
        String q = "UPDATE student SET email=? WHERE id=?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(q)) {

            ps.setString(1, newEmail);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("\nUpdated");
            else
                System.out.println("\nID not found");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deleteStudent(int id) {
        String q = "DELETE FROM student WHERE id=?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(q)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("\nDeleted");
            else
                System.out.println("\nID not found");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
