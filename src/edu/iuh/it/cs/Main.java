
/**
 * @description: Chương trình menu để quản lý khóa học
 */


package edu.iuh.it.cs;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CourseList list = new CourseList(100);
        int choice;

        do {
            System.out.println("\n===== COURSE MENU =====");
            System.out.println("1. Add Course");
            System.out.println("2. Remove Course");
            System.out.println("3. Find by ID");
            System.out.println("4. Find by Title");
            System.out.println("5. Find by Department");
            System.out.println("6. Sort by Title");
            System.out.println("7. Find Max Credit Courses");
            System.out.println("8. Find Department with Most Courses");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            choice = sc.nextInt(); sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("ID: "); String id = sc.nextLine();
                    System.out.print("Title: "); String title = sc.nextLine();
                    System.out.print("Credit: "); int credit = sc.nextInt(); sc.nextLine();
                    System.out.print("Department: "); String dept = sc.nextLine();
                    list.addCourse(new Course(id, title, credit, dept));
                    break;
                case 2:
                    System.out.print("Enter ID to remove: ");
                    list.removeCourse(sc.nextLine());
                    break;
                case 3:
                    System.out.print("Enter ID: ");
                    System.out.println(list.findById(sc.nextLine()));
                    break;
                case 4:
                    System.out.print("Enter Title keyword: ");
                    Course[] foundTitle = list.findByTitle(sc.nextLine());
                    printCourses(foundTitle);
                    break;
                case 5:
                    System.out.print("Enter Department: ");
                    Course[] foundDept = list.findByDepartment(sc.nextLine());
                    printCourses(foundDept);
                    break;
                case 6:
                    printCourses(list.sortByTitle());
                    break;
                case 7:
                    printCourses(list.findMaxCreditCourses());
                    break;
                case 8:
                    System.out.println("Department with most courses: " + list.findDepartmentWithMostCourses());
                    break;
            }
        } while (choice != 0);

        sc.close();
    }

    private static void printCourses(Course[] arr) {
        if (arr == null || arr.length == 0) {
            System.out.println("No courses found.");
            return;
        }
        System.out.printf("%-10s %-20s %-5s %-15s\n", "ID", "Title", "Cred", "Department");
        for (Course c : arr) {
            System.out.println(c);
        }
    }
}