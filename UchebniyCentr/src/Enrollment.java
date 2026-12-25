import java.util.Date;

public class Enrollment {
    private int idEnrollment;
    private String studentFio;
    private String courseTitle;
    private Date startDate;
    private String status;
    private int grade;

    public Enrollment(int idEnrollment, String studentFio, String courseTitle, Date startDate, String status, int grade) {
        this.idEnrollment = idEnrollment;
        this.studentFio = studentFio;
        this.courseTitle = courseTitle;
        this.startDate = startDate;
        this.status = status;
        this.grade = grade;
    }

    public int getIdEnrollment() { return idEnrollment; }
    public String getStudentFio() { return studentFio; }
    public String getCourseTitle() { return courseTitle; }
    public Date getStartDate() { return startDate; }
    public String getStatus() { return status; }
    public int getGrade() { return grade; }
}
