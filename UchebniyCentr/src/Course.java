public class Course {
    private int idCourse;
    private String teacherFio;
    private String title;
    private int hours;
    private double price;

    public Course(int idCourse, String teacherFio, String title, int hours, double price) {
        this.idCourse = idCourse;
        this.teacherFio = teacherFio;
        this.title = title;
        this.hours = hours;
        this.price = price;
    }

    public int getIdCourse() { return idCourse; }
    public String getTeacherFio() { return teacherFio; }
    public String getTitle() { return title; }
    public int getHours() { return hours; }
    public double getPrice() { return price; }
}
