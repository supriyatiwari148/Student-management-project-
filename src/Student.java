public class Student {

    private int id;
    private String name;
    private String course;
    private int semester;
    private String email;
    private String phone;

    // Default Constructor
    public Student() {
    }

    // Constructor without ID (for adding new students)
    public Student(String name, String course, int semester, String email, String phone) {
        this.name = name;
        this.course = course;
        this.semester = semester;
        this.email = email;
        this.phone = phone;
    }

    // Constructor with ID (for updating or retrieving students)
    public Student(int id, String name, String course, int semester, String email, String phone) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.semester = semester;
        this.email = email;
        this.phone = phone;
    }

    // Getters and Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    // Display Student Information
    @Override
    public String toString() {
        return "\n-------------------------------------" +
               "\nStudent ID : " + id +
               "\nName       : " + name +
               "\nCourse     : " + course +
               "\nSemester   : " + semester +
               "\nEmail      : " + email +
               "\nPhone      : " + phone +
               "\n-------------------------------------";
    }
}