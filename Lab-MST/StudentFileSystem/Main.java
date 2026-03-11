package StudentFileSystem;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManager sm = new StudentManager();

        int choice;

        do {

            System.out.println("\n1 Add Student");
            System.out.println("2 Show Students");
            System.out.println("3 Exit");

            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch(choice) {

                case 1:
                    sm.writeStudent();
                    break;

                case 2:
                    sm.readStudents();
                    break;

                case 3:
                    System.out.println("Program Ended");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while(choice != 3);

    }
}