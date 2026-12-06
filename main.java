
import java.util.Scanner;

class Main {

   public static void main(String[] var0) {
      Scanner scanner = new Scanner(System.in);
      int choice;

      welcome();

      do {

      choice = displayMenu(scanner);
      processChoice(choice);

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
      return scanner.nextInt();
   }

   static void processChoice(int choice) {

      switch (choice) {
         case 1:
            System.out.println("STUDENT MANAGEMENT SELECTED!");
            break;
         case 2:
            System.out.println("TEACHER MANAGEMENT SELECTED!");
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
}
