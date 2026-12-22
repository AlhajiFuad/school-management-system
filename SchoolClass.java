
import java.util.ArrayList;

public class SchoolClass {

    private String classId;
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
    
    // TODO 4: add / remove Student methods
    
}
