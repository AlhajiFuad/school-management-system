

public class Teacher {

    // Scanner scanner = new Scanner(System.in);

    // Teacher Information
    private String teacherId;
    private String fullName;
    private int age;
    private String gender;
    private String subject;
    private String phoneNumber;

    public Teacher(String teacherId, String fullName, int age, String gender, String subject, String phoneNumber) {
        this.teacherId = teacherId;
        this.fullName = fullName;
        this.age = age;
        this.gender = gender;
        this.subject = subject;
        this.phoneNumber = phoneNumber;

    }

    public String getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(String teacherId) {
        this.teacherId = teacherId;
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

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void displayTeacherInformation() {
        System.out.println("\n===== TEACHER DETAILS =====");

        System.out.println("Teacher ID: " + teacherId);
        System.out.println("Full Name: " + fullName);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Subject: " + subject);
        System.out.println("Phone Number: " + phoneNumber + "\n");

    }

}
