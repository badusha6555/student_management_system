import exception.StudentNotFoundException;
import model.Student;
import service.StudentServices;

import java.util.Scanner;

public class Main {
    public static void main(String []args)throws Exception{
        StudentServices studentServices= new StudentServices();
        Scanner scanner = new Scanner(System.in);
        while (true){
            System.out.println("\n1.Add  2.View   3.Search   4.Delete   5.Exit ");
            int choice=scanner.nextInt();

            try {
                switch (choice){
                    case 1:
                        System.out.print("ID");
                        int id = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Name");
                        String name = scanner.nextLine();
                        System.out.print("Age");
                        int age=scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Course");
                        String course=scanner.nextLine();

                        studentServices.addStudent(new Student(id,name,age,course));
                        System.out.println("Student added successfully");
                        break;

                    case 2:
                      studentServices.getAllStudents().forEach(System.out::println);
                      break;
                    case 3:
                        System.out.println("Enter your id");
                        int searchId=scanner.nextInt();
                        System.out.println(studentServices.getStudentById(searchId));
                        break;
                    case 4:
                        System.out.print("Enter ID: ");
                        int delId = scanner.nextInt();
                        studentServices.deleteStudent(delId);
                        System.out.println("Deleted successfully");
                        break;
                    case 5:
                        System.exit(0);


                }
            }catch (StudentNotFoundException e){
                System.out.println(e.getMessage());
            }
        }
    }
}
