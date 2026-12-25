public class Teacher {
    private int idTeacher;
    private String lastName;
    private String firstName;
    private String middleName;
    private String specialization;
    private String phone;

    public Teacher(int idTeacher, String lastName, String firstName, String middleName, String specialization, String phone) {
        this.idTeacher = idTeacher;
        this.lastName = lastName;
        this.firstName = firstName;
        this.middleName = middleName;
        this.specialization = specialization;
        this.phone = phone;
    }

    public int getIdTeacher() { return idTeacher; }
    public String getLastName() { return lastName; }
    public String getFirstName() { return firstName; }
    public String getMiddleName() { return middleName; }
    public String getSpecialization() { return specialization; }
    public String getPhone() { return phone; }
}
