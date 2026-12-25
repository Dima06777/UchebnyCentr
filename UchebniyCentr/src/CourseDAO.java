import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourseDAO {
    public List<Course> getAllCourses() {
        List<Course> list = new ArrayList<>();
        String sql = "SELECT c.*, CONCAT(t.last_name, ' ', t.first_name) AS teacher_fio " +
                     "FROM courses c LEFT JOIN teachers t ON c.id_teacher = t.id_teacher";
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Course(
                    rs.getInt("id_course"),
                    rs.getString("teacher_fio"),
                    rs.getString("title"),
                    rs.getInt("hours"),
                    rs.getDouble("price")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
