import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentDAO {
    public List<Enrollment> getAllEnrollments() {
        List<Enrollment> list = new ArrayList<>();
        String sql = "SELECT e.*, CONCAT(s.last_name, ' ', s.first_name) AS student_fio, c.title AS course_title " +
                     "FROM enrollments e " +
                     "LEFT JOIN students s ON e.id_student = s.id_student " +
                     "LEFT JOIN courses c ON e.id_course = c.id_course";
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Enrollment(
                    rs.getInt("id_enrollment"),
                    rs.getString("student_fio"),
                    rs.getString("course_title"),
                    rs.getDate("start_date"),
                    rs.getString("status"),
                    rs.getInt("grade")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
