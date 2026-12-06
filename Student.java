public class Student {

    // Student Information 

    int studentId;
    String fullName;
    int age;
    String gender;
    String studentClass;
    String address;
    String guardianName;
    String guardianPhone;

    public void displayStudentInformation() {

    System.out.println("\n===== STUDENT DETAILS =====");

    System.out.println("Student ID: " + studentId);
    System.out.println("Full Name: " + fullName);
    System.out.println("Age: " + age);
    System.out.println("Gender: " + gender);
    System.out.println("Class: " + studentClass);
    System.out.println("Address: " + address);
    System.out.println("Guardian: " + guardianName);
    System.out.println("Guardian Phone: " + guardianPhone);

}
}
