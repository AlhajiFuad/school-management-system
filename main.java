class Main {

   public static void main(String[] var0) {
      // System.out.println("Hello World!");
      System.out.println("==============================");
      System.out.println("     SCHOOL MANAGEMENT SYSTEM");
      System.out.println("==============================");
      System.out.println("Welcome to our school!");
      System.out.println("Application Version: 1.0");
      System.out.println("Developer: AlhajiFuad");
      System.out.println("==============================");

      // Create a School object
      School mySchool = new School();

      // Assign school information
      mySchool.schoolName = "Bright Future Academy";
      mySchool.address = "Accra, Ghana";
      mySchool.telephone = "0241234567";
      mySchool.email = "info@brightfuture.edu.gh";
      mySchool.schoolType = "Senior High School";
      mySchool.motto = "Knowledge is Power";
      mySchool.academicYear = "2026/2027";
      mySchool.principalName = "Alhaji";
      mySchool.numberOfStudents = 1000;

      // Display school information
      mySchool.displaySchoolInformation();

      Student student1 = new Student();

      student1.studentId = 1001;
      student1.fullName = "John Mensah";
      student1.age = 16;
      student1.gender = "Male";
      student1.studentClass = "SHS 1";
      student1.address = "Accra";
      student1.guardianName = "Mr Mensah";
      student1.guardianPhone = "0241234567";

      student1.displayStudentInformation();
   }
}
