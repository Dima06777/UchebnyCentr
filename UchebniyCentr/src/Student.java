import java.util.Date;

public class Student {
    private int idStudent;
    private String lastName;
    private String firstName;
    private String middleName;
    private Date birthDate;
    private String phone;
    private String email;

    public Student(int idStudent, String lastName, String firstName, String middleName, Date birthDate, String phone, String email) {
        this.idStudent = idStudent;
        this.lastName = lastName;
        this.firstName = firstName;
        this.middleName = middleName;
        this.birthDate = birthDate;
        this.phone = phone;
        this.email = email;
    }

    public int getIdStudent() { return idStudent; }
    public String getLastName() { return lastName; }
    public String getFirstName() { return firstName; }
    public String getMiddleName() { return middleName; }
    public Date getBirthDate() { return birthDate; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
}
