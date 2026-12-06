public class Student {

    // Student Information

    String studentId;
    String fullName;
    int age;
    String gender;
    String studentClass;
    // String address;
    // String guardianName;
    // String guardianPhone;

    Student(String studentId, String fullName, int age, String gender, String studentClass) {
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
}
