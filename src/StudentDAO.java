import java.sql.*;
import java.util.ArrayList;

public class StudentDAO {

    // Add Student
    public void addStudent(Student student) {

        String sql = "INSERT INTO students(name, course, semester, email, phone) VALUES(?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, student.getName());
            ps.setString(2, student.getCourse());
            ps.setInt(3, student.getSemester());
            ps.setString(4, student.getEmail());
            ps.setString(5, student.getPhone());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("\nStudent Added Successfully.");
            }

        } catch (SQLException e) {
            System.out.println("Error Adding Student!");
            e.printStackTrace();
        }
    }

    // Display All Students
    public void displayStudents() {

        String sql = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n========== STUDENT LIST ==========");

            while (rs.next()) {

                Student student = new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("course"),
                        rs.getInt("semester"),
                        rs.getString("email"),
                        rs.getString("phone"));

                System.out.println(student);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Search Student by ID
    public Student searchStudent(int id) {

        String sql = "SELECT * FROM students WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("course"),
                        rs.getInt("semester"),
                        rs.getString("email"),
                        rs.getString("phone"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Update Student
    public void updateStudent(Student student) {

        String sql = "UPDATE students SET name=?, course=?, semester=?, email=?, phone=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, student.getName());
            ps.setString(2, student.getCourse());
            ps.setInt(3, student.getSemester());
            ps.setString(4, student.getEmail());
            ps.setString(5, student.getPhone());
            ps.setInt(6, student.getId());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("\nStudent Updated Successfully.");
            } else {
                System.out.println("\nStudent Not Found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Delete Student
    public void deleteStudent(int id) {

        String sql = "DELETE FROM students WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("\nStudent Deleted Successfully.");
            } else {
                System.out.println("\nStudent Not Found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Get All Students
    public ArrayList<Student> getAllStudents() {

        ArrayList<Student> list = new ArrayList<>();

        String sql = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Student student = new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("course"),
                        rs.getInt("semester"),
                        rs.getString("email"),
                        rs.getString("phone"));

                list.add(student);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}