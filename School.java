public class School {

    // School Information 
    public String schoolName;
    public String address;
    String telephone;
    String email;
    String schoolType;
    String motto;
    String academicYear;
    String principalName;
    public int numberOfStudents; 

    public void displaySchoolInformation() {

        System.out.println("SCHOOL INFORMATION");
        System.out.println("---------------------------");
        System.out.println("School Name: " + schoolName);
        System.out.println("Address: " + address);
        System.out.println("Telephone: " + telephone);
        System.out.println("Email: " + email);
        System.out.println("School Type: " + schoolType);
        System.out.println("Motto: " + motto);
        System.out.println("Academic Year: " + academicYear);
        System.out.println("Principal: " + principalName);
        System.out.println("Number of Students: " + numberOfStudents);

    }
}

