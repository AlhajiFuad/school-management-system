
import java.util.ArrayList;
import java.util.Scanner;

class Main {

   static ArrayList<Student> students = new ArrayList<>();
   static ArrayList<Teacher> teachers = new ArrayList<>();

   public static void main(String[] var0) {

      Scanner scanner = new Scanner(System.in);
      int choice;

      // Student stu1 = new Student("STU001", "Christian Opoku", 24, "Male", "JHS 3");

      welcome();

      do {

         choice = displayMenu(scanner);
         processChoice(choice, scanner);

      } while (choice != 9);

      scanner.close();
   }

   static void welcome() {

      System.out.println("==============================");
      System.out.println("   SCHOOL MANAGEMENT SYSTEM");
      System.out.println("==============================");
      System.out.println("Welcome to our school!");
      System.out.println("Version: 1.0");
      // System.out.println("Developer: AlhajiFuad");
      System.out.println("==============================");

   }

   static int displayMenu(Scanner scanner) {

      System.out.println("==============================");
      System.out.println("          MAIN MENU");
      System.out.println("==============================");
      System.out.println();
      System.out.println("1. Student Management");
      System.out.println("2. Teacher Management");
      System.out.println("3. Class Management");
      System.out.println("4. Subject Management");
      System.out.println("5. Attendance Management");
      System.out.println("6. Examination Management");
      System.out.println("7. Fees Management");
      System.out.println("8. Reports");
      System.out.println("9. Exit");
      System.out.println();
      System.out.println("==============================");

      System.out.print("Enter your choice: ");
      return getValidChoice(scanner, 1, 9);
   }

   static void processChoice(int choice, Scanner scanner) {

      switch (choice) {
         case 1:
            // System.out.println("STUDENT MANAGEMENT SELECTED!");
            int studentChoice;
            do {
               studentChoice = studentMenu(scanner);

               switch (studentChoice) {

                  case 1:
                     registerStudent(scanner);
                     // System.out.println("REGISTER STUDENT SELECTED!");
                     break;

                  case 2:
                     viewAllStudents();
                     // System.out.println("VIEW ALL STUDENTS SELECTED!");
                     break;

                  case 3:
                     searchStudent(scanner);
                     // System.out.println("SEARCH STUDENT SELECTED!");
                     break;

                  case 4:
                     updateStudent(scanner);
                     // System.out.println("UPDATE STUDENT SELECTED!");
                     break;

                  case 5:
                     deleteStudent(scanner);
                     // System.out.println("DELETE STUDENT SELECTED!");
                     break;

                  case 6:
                     System.out.println("Returning to Main Menu...");
                     break;

                  default:
                     System.out.println("Invalid Choice!");
               }
            } while (studentChoice != 6);
            break;

         case 2:
            int teacherChoice;
            do {
               teacherChoice = teacherMenu(scanner);

               switch (teacherChoice) {
                  case 1:
                     registerTeacher(scanner);
                     break;
                  case 2:
                     viewAllTeachers();
                     break;
                  case 3:
                     searchTeacher(scanner);
                     break;
                  case 4:
                     updateTeacher(scanner);
                     break;
                  case 5:
                     deleteTeacher(scanner);
                     break;
                  case 6:
                     System.out.println("Returning to Main Menu...");
                     break;
                  default:
                     System.out.println("Invalid Choice!");
               }
            } while (teacherChoice != 6);
            // System.out.println("TEACHER MANAGEMENT SELECTED!");
            break;
         case 3:
            System.out.println("CLASS MANAGEMENT SELECTED!");
            break;
         case 4:
            System.out.println("SUBJECT MANAGEMENT SELECTED!");
            break;
         case 5:
            System.out.println("ATTENDANCE MANAGEMENT SELECTED!");
            break;
         case 6:
            System.out.println("EXAMINATION MANAGEMENT SELECTED!");
            break;
         case 7:
            System.out.println("FEES MANAGEMENT SELECTED!");
            break;
         case 8:
            System.out.println("REPORTS SELECTED!");
            break;
         case 9:
            System.out.println("Exiting School Management System");
            break;
         default:
            System.out.println("Invalid Choice!");
      }

   }

   static int studentMenu(Scanner scanner) {

      System.out.println("==============================");
      System.out.println("    STUDENT MANAGEMENT");
      System.out.println("==============================");
      System.out.println();
      System.out.println("1. Register Student");
      System.out.println("2. View All Students");
      System.out.println("3. Search Student");
      System.out.println("4. Update Student");
      System.out.println("5. Delete Student");
      System.out.println("6. Back to Main Menu");
      System.out.println("==============================");

      System.out.print("Enter your choice: ");
      return getValidChoice(scanner, 1, 6);
   }

   static int getValidChoice(Scanner scanner, int min, int max) {

      int choice;
      while (true) {
         String input = scanner.nextLine();

         try {
            choice = Integer.parseInt(input);

            if (choice >= min && choice <= max) {
               return choice;
            }

            System.out.println("Invalid choice! Select between " + min + " and " + max + ".");

         } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter a number.");
         }

         System.out.print("Enter your choice: ");

      }
   }

   static Student registerStudent(Scanner scanner) {

      System.out.println("\n===== REGISTER STUDENT =====");

      System.out.print("Enter Student ID: ");
      String studentId = scanner.nextLine();

      System.out.print("Enter Full Name: ");
      String fullName = scanner.nextLine();

      System.out.print("Enter age: ");
      int age = Integer.parseInt(scanner.nextLine());

      System.out.print("Enter Gender: ");
      String gender = scanner.nextLine();

      System.out.print("Enter Class: ");
      String studentClass = scanner.nextLine();

      Student student = new Student(studentId, fullName, age, gender, studentClass);

      students.add(student);

      System.out.println("\nStudent registered successfully!");

      student.displayStudentInformation();

      return student;
   }

   static void viewAllStudents() {

      if (students.isEmpty()) {
         System.out.println("No students registered yet!");
      } else {
         System.out.println("\n===== ALL STUDENTS =====");
         for (Student student : students) {
            student.displayStudentInformation();
         }
      }
   }

   static void searchStudent(Scanner scanner) {

      System.out.println("\n===== SEARCH STUDENT =====");

      System.out.print("Enter Student ID: ");
      String searchId = scanner.nextLine();

      boolean found = false;

      for (Student student : students) {

         if (student.getStudentId().equalsIgnoreCase(searchId)) {
            student.displayStudentInformation();
            found = true;
            break;

         }
      }

      if (!found) {
         System.out.println("Student not found!");
      }

   }

   public static void updateStudent(Scanner scanner) {

      System.out.print("Enter Student ID to update: ");
      String searchId = scanner.nextLine();

      boolean found = false;

      for (Student student : students) {

         if (student.getStudentId().equalsIgnoreCase(searchId)) {
            found = true;
            System.out.println("\n--- Current Student Details ---");
            student.displayStudentInformation();

            System.out.print("\nEnter New Details");

            System.out.print("Enter new full name: ");
            String name = scanner.nextLine();

            System.out.print("Enter new age: ");
            int age = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter new gender: ");
            String gender = scanner.nextLine();

            System.out.print("Enter new class: ");
            String studentClass = scanner.nextLine();

            student.setFullName(name);
            student.setAge(age);
            student.setGender(gender);
            student.setStudentClass(studentClass);

            System.out.println("\nStudent updated successfully!");

            break;
         }
      }
      if (!found) {
         System.out.println("Student not found!");
      }
   }

   public static void deleteStudent(Scanner scanner) {

      System.out.println("\n===== DELETE STUDENT =====");
      // scanner.nextLine();
      System.out.print("Enter Student ID to delete: ");
      String deleteId = scanner.nextLine();
      boolean found = false;
      boolean confirmed = false;
      Student deleteStudent = null;

      for (Student student : students) {
         if (student.getStudentId().equalsIgnoreCase(deleteId)) {
            found = true;
            student.displayStudentInformation();
            System.out.print("\nAre you sure you want to delete this student? (yes/no): ");
            String confirm = scanner.nextLine();
            if (confirm.equalsIgnoreCase("yes")) {
               confirmed = true;
               deleteStudent = student;
               break;
            } else {
               System.out.println("");
               break;
            }
         }

      }
      if (found && confirmed) {
         students.remove(deleteStudent);
         System.out.println("\nStudent deleted successfully!");
      } else if (found) {
         System.out.println("\nStudent deletion cancelled!");
      } else {
         System.out.println("\nStudent not found");
      }
   }

   static public int teacherMenu(Scanner scanner) {

      System.out.println("==============================");
      System.out.println("    TEACHER MANAGEMENT");
      System.out.println("==============================");
      System.out.println();
      System.out.println("1. Register Teacher");
      System.out.println("2. View All Teachers");
      System.out.println("3. Search Teacher");
      System.out.println("4. Update Teacher");
      System.out.println("5. Delete Teacher");
      System.out.println("6. Back to Main Menu");
      System.out.println("==============================");
      System.out.print("Enter your choice: ");
      return getValidChoice(scanner, 1, 6);
   }

   static Teacher registerTeacher(Scanner scanner) {
      System.out.println("\n===== REGISTER TEACHER =====");

      System.out.println("Enter Teacher ID: ");
      String teacherId = scanner.nextLine();
      boolean exists;
      
      do { 
          exists = false;

         for (Teacher teacher : teachers) {
            if (teacher.getTeacherId().equalsIgnoreCase(teacherId)) {
               exists = true;
               System.out.println("Teacher ID already exist, use different ID.");
               System.out.print("Enter a different Teacher ID: ");
               teacherId = scanner.nextLine();
               break;
            }
         }
      } while (exists);

      System.out.println("Enter Full Name: ");
      String fullName = scanner.nextLine();

      System.out.print("Enter age: ");
      int age = Integer.parseInt(scanner.nextLine());

      while (age < 18 || age > 70) {
         System.out.println("Age can't be " + age + ". Try again...");
         System.out.print("Enter a valid age: ");
         age = Integer.parseInt(scanner.nextLine());
      }

      System.out.println("Enter Gender: ");
      String gender = scanner.nextLine();

      System.out.println("Enter Subject: ");
      String subject = scanner.nextLine();

      System.out.println("Enter Phone Number");
      String phoneNumber = scanner.nextLine();

      Teacher teacher = new Teacher(teacherId, fullName, age, gender, subject, phoneNumber);
      teachers.add(teacher);

      System.out.println("\nTeacher registered successfully!");

      teacher.displayTeacherInformation();

      return teacher;
   }

   static void viewAllTeachers() {
      if (teachers.isEmpty()) {
         System.out.println("No Teachers registered yet!");
      } else {
         System.out.println("\n===== ALL TEACHERS =====");
         for (Teacher teacher : teachers) {
            teacher.displayTeacherInformation();
         }
      }
   }

   static void searchTeacher(Scanner scanner) {
      System.out.println("\n===== SEARCH TEACHER =====");
      System.out.print("Enter Teacher ID: ");
      String searchId = scanner.nextLine();

      boolean found = false;
      for (Teacher teacher : teachers) {
         if (teacher.getTeacherId().equalsIgnoreCase(searchId)) {
            teacher.displayTeacherInformation();
            found = true;
            break;
         }
      }
      if (!found) {
         System.out.println("Teacher not found!");
      }
   }

   static void updateTeacher(Scanner scanner) {
      System.out.println("Enter Teacher ID to update: ");
      String searchId = scanner.nextLine();

      boolean found = false;
      for (Teacher teacher : teachers) {
         if (teacher.getTeacherId().equalsIgnoreCase(searchId)) {
            found = true;
            System.out.println("\n--- Current Teacher Details ---");
            teacher.displayTeacherInformation();

            System.out.println("\nEnter New Details");

            System.out.print("Enter new full name: ");
            String name = scanner.nextLine();

            System.out.print("Enter new age: ");
            int age = Integer.parseInt(scanner.nextLine());

            while (age < 18 || age > 70) {
               System.out.println("Age can't be " + age + ". Try again...");
               System.out.print("Enter a valid age: ");
               age = Integer.parseInt(scanner.nextLine());
            }

            System.out.println("Enter new gender: ");
            String gender = scanner.nextLine();

            System.out.print("Enter new subject: ");
            String subject = scanner.nextLine();

            System.out.print("Enter new phone number: ");
            String phoneNumber = scanner.nextLine();

            teacher.setFullName(name);
            teacher.setAge(age);
            teacher.setGender(gender);
            teacher.setSubject(subject);
            teacher.setPhoneNumber(phoneNumber);

            System.out.println("\nTeacher updated successfully!");

            break;
         }
      }
      if (!found) {
         System.out.println("Teacher not found!");
      }
   }

   static void deleteTeacher(Scanner scanner) {
      System.out.println("\n===== DELETE TEACHER =====");
      // scanner.nextLine();
      System.out.print("Enter Teacher ID to delete: ");
      String deleteId = scanner.nextLine();
      boolean found = false;
      boolean confirmed = false;
      Teacher deleteTeacher = null;

      for (Teacher teacher : teachers) {
         if (teacher.getTeacherId().equalsIgnoreCase(deleteId)) {
            found = true;
            teacher.displayTeacherInformation();
            System.out.println("\nAre you sure you want to delete this teacher? (yes/no): ");
            String confirm = scanner.nextLine();
            if (confirm.equalsIgnoreCase("yes")) {
               deleteTeacher = teacher;
               confirmed = true;
               break;
            }
         }

      }
      if (found && confirmed) {
         teachers.remove(deleteTeacher);
         System.out.println("\nTeacher deleted successfully!");
      } else if (found) {
         System.out.println("\nTeacher deletion cancelled!");
      } else {
         System.out.println("\nTeacher not found!");
      }
   }

}
