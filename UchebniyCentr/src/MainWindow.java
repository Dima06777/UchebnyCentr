import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MainWindow extends JFrame {
    private JTabbedPane tabbedPane;
    private JTable tableTeachers, tableCourses, tableStudents, tableEnrollments;

    public MainWindow() {
        super("Информационная система «Учебный центр»");
        setSize(900, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Database.testConnection();

        tabbedPane = new JTabbedPane();
        tableTeachers = new JTable();
        tableCourses = new JTable();
        tableStudents = new JTable();
        tableEnrollments = new JTable();

        tabbedPane.addTab("Преподаватели", createTablePanel(tableTeachers, "Преподаватели"));
        tabbedPane.addTab("Курсы", createTablePanel(tableCourses, "Курсы"));
        tabbedPane.addTab("Студенты", createTablePanel(tableStudents, "Студенты"));
        tabbedPane.addTab("Обучение", createTablePanel(tableEnrollments, "Журнал записи на обучение"));

        JPanel buttonPanel = new JPanel();
        JButton refreshButton = new JButton("Обновить данные");
        JButton exitButton = new JButton("Выход");

        refreshButton.addActionListener(e -> loadAllData());
        exitButton.addActionListener(e -> System.exit(0));

        buttonPanel.add(refreshButton);
        buttonPanel.add(exitButton);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(tabbedPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        add(mainPanel);

        loadAllData();
    }

    private JPanel createTablePanel(JTable table, String title) {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    private void loadAllData() {
        loadTeachers();
        loadCourses();
        loadStudents();
        loadEnrollments();
    }

    private void loadTeachers() {
        List<Teacher> list = new TeacherDAO().getAllTeachers();
        DefaultTableModel model = new DefaultTableModel(
            new Object[]{"ID", "Фамилия", "Имя", "Отчество", "Специализация", "Телефон"}, 0);
        for (Teacher t : list) {
            model.addRow(new Object[]{t.getIdTeacher(), t.getLastName(), t.getFirstName(), t.getMiddleName(), t.getSpecialization(), t.getPhone()});
        }
        tableTeachers.setModel(model);
    }

    private void loadCourses() {
        List<Course> list = new CourseDAO().getAllCourses();
        DefaultTableModel model = new DefaultTableModel(
            new Object[]{"ID", "Название курса", "Преподаватель", "Часы", "Стоимость (руб.)"}, 0);
        for (Course c : list) {
            model.addRow(new Object[]{c.getIdCourse(), c.getTitle(), c.getTeacherFio(), c.getHours(), c.getPrice()});
        }
        tableCourses.setModel(model);
    }

    private void loadStudents() {
        List<Student> list = new StudentDAO().getAllStudents();
        DefaultTableModel model = new DefaultTableModel(
            new Object[]{"ID", "Фамилия", "Имя", "Отчество", "Дата рождения", "Телефон", "Email"}, 0);
        for (Student s : list) {
            model.addRow(new Object[]{s.getIdStudent(), s.getLastName(), s.getFirstName(), s.getMiddleName(), s.getBirthDate(), s.getPhone(), s.getEmail()});
        }
        tableStudents.setModel(model);
    }

    private void loadEnrollments() {
        List<Enrollment> list = new EnrollmentDAO().getAllEnrollments();
        DefaultTableModel model = new DefaultTableModel(
            new Object[]{"ID записи", "Студент", "Курс", "Дата начала", "Статус", "Оценка"}, 0);
        for (Enrollment en : list) {
            model.addRow(new Object[]{en.getIdEnrollment(), en.getStudentFio(), en.getCourseTitle(), en.getStartDate(), en.getStatus(), en.getGrade()});
        }
        tableEnrollments.setModel(model);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainWindow().setVisible(true));
    }
}
