package StudentFileSystem;

import java.io.*;
import java.util.*;

class StudentManager {

    Scanner sc = new Scanner(System.in);
    String fileName = "students.txt";

    void writeStudent() {

        try {

            FileWriter fw = new FileWriter(fileName, true);
            BufferedWriter bw = new BufferedWriter(fw);

            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Marks: ");
            double marks = sc.nextDouble();

            Student s = new Student(id, name, marks);

            bw.write(s.toString());
            bw.newLine();

            bw.close();

            System.out.println("Student saved successfully");

        }
        catch(InputMismatchException e) {
            System.out.println("Invalid input type");
            sc.nextLine(); 
        }
        catch(IOException e) {
            System.out.println("File writing error");
        }
    }

    void readStudents() {

        try {

            File file = new File(fileName);

            if(!file.exists()) {
                System.out.println("File does not exist");
                return;
            }

            BufferedReader br = new BufferedReader(new FileReader(file));

            String line;

            while((line = br.readLine()) != null) {

                String data[] = line.split(",");

                System.out.println("ID: " + data[0] +
                        " Name: " + data[1] +
                        " Marks: " + data[2]);
            }

            br.close();

        }
        catch(IOException e) {
            System.out.println("File reading error");
        }
    }
}
