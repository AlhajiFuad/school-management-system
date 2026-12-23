
import java.util.ArrayList;

public class SchoolClass {

    private final String classId;
    private String className;
    private String academicYear;
    private Teacher classTeacher;
    private ArrayList<Student> students;

    public SchoolClass(String classId, String className, String academicYear) {

        this.classId = classId;
        this.className = className;
        this.academicYear = academicYear;
        this.students = new ArrayList<>();

    }

    public String getClassId() {
        return classId;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public String getAcademicYear() {
        return academicYear;
    }

    public void setAcademicYear(String academicYear) {
        this.academicYear = academicYear;
    }

    public Teacher getClassTeacher() {
        return classTeacher;
    }

    public void setClassTeacher(Teacher classTeacher) {
        this.classTeacher = classTeacher;
    }

    public ArrayList<Student> getStudents() {
        return students;
    }

    public void displayClassInformation() {
        System.out.println("\n===== CLASS DETAILS =====");

        System.out.println("Class ID: " + classId);
        System.out.println("Class Name: " + className);
        System.out.println("Academic Year: " + academicYear);

        if (classTeacher == null) {
            System.out.println("Class Teacher Name: Not assigned");
        } else {
            System.out.println("Class Teacher Name: " + classTeacher.getFullName());
        }

        System.out.println("Number of Students: " + students.size());
    }

    public void addStudent(Student student) {
        if (student == null) {
            System.out.println("Invalid student!");
            return;
        }
        boolean exists = false;

        for (Student stud : students) {
            if (stud.getStudentId().equalsIgnoreCase(student.getStudentId())) {
                exists = true;
                break;
            }
        }

        if (exists) {
            System.out.println("Student already exist!");
        } else {
            students.add(student);
            System.out.println("Student added successfully!");
        }

    }

    public void removeStudent(Student student) {
        if (student == null) {
            System.out.println("Invalid student!");
            return;
        }
        boolean found = false;

        if (students.isEmpty()) {
            System.out.println("Class is empty, there are no student in this class!");
            return;
        } else {
            for (Student stud : students) {
                if (stud.getStudentId().equalsIgnoreCase(student.getStudentId())) {
                    student = stud;
                    found = true;
                    break;
                }
            }
        }

        if (found) {
            students.remove(student);
            System.out.println("Student removed successfully!");
        } else {
            System.out.println("Student is not found in this class!");
        }

    }

}
