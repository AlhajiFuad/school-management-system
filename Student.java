public class Student {

    // Student Information

    private String studentId;
    private String fullName;
    private int age;
    private String gender;
    private String studentClass;
    // String address;
    // String guardianName;
    // String guardianPhone;

    public Student(String studentId, String fullName, int age, String gender, String studentClass) {
        this.studentId = studentId;
        this.fullName = fullName;
        this.age = age;
        this.gender = gender;
        this.studentClass = studentClass;
    }
    

    public void displayStudentInformation() {

        System.out.println("\n===== STUDENT DETAILS =====");

        System.out.println("Student ID: " + studentId);
        System.out.println("Full Name: " + fullName);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Class: " + studentClass);
        // System.out.println("Address: " + address);
        // System.out.println("Guardian: " + guardianName);
        // System.out.println("Guardian Phone: " + guardianPhone);

    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getStudentClass() {
        return studentClass;
    }

    public void setStudentClass(String studentClass) {
        this.studentClass = studentClass;
    }
}
