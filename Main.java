import java.util.ArrayList;
import java.util.Scanner;

class  Student {
    int rollNo;
    String name ;
    String course;
    double marks;

    Student (int rollNo, String name, String course, double marks){
        this. rollNo = rollNo;
        this. name = name;
        this. course = course;
        this. marks = marks;
        

    }

    void display(){
        System.out.println("Roll No: " + rollNo + " | Name: " + name + " | Course: " + course + " | Marks: " + marks);

    }


}

public class Main {
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main (String[] args){
          
        int choice ;
        do {
        

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by Roll NO");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                addStudent();
                break;
                case 2:
                viewStudents();
                break;
                case 3:
                searchStudent();
                break;
                case 4:
                    deleteStudents();
                    break;
                    case 5:
                   System.out.println("Thank buddy! Exiting...");
                   break;
                   default:
                    System.out.println("invalid choice! please try again." );



            }
 
        } while (choice != 5);

    }

    static void addStudent() {
        System.out.print("Enter Roll No: ");
        int rollNo = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name : ");
        String name = sc.nextLine();
        System.out.print("Enter Course: ");
        String course = sc.nextLine();
        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        students.add(new Student(rollNo, name, course, marks));
        System.out.println("Student Added Successfully!");
    }

    static void viewStudents(){
        if (students.isEmpty()){
            System.out.println("No Students Found!");

        } else {
            for (Student s : students) {
                s. display();
            }
        }

    }

    static void searchStudent() {
    System.out.println("Enter Roll No to Search: ");
    int rollNo = sc.nextInt();
    boolean found =  false;

    for (Student s: students){
        if (s. rollNo == rollNo){
            s.display();
            found = true;
            break;

        }
    }
    
    if (!found) System.out.println("Student Not Found! ");

}

static void deleteStudents() {
    System.out.print("Enter Roll No to Delete: ");

    int rollNo = sc.nextInt();
    boolean removed = students.removeIf(s -> s.rollNo == rollNo);
    if (removed) System.out.println("Student Deleted Successfully!");
    else System.out.println("Student not Found!");
}

}