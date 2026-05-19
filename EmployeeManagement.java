import java.util.ArrayList;
import java.util.Scanner;

public class EmployeeManagement {

    ArrayList<Employee> employees = new ArrayList<>();

    Scanner sc = new Scanner(System.in);

    // ADD EMPLOYEE
    public void addEmployee() {

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        employees.add(new Employee(id, name, department));

        System.out.println("Employee Added Successfully!");
    }

    // VIEW EMPLOYEES
    public void viewEmployees() {

        if (employees.isEmpty()) {

            System.out.println("No Employees Available!");
            return;
        }

        for (Employee e : employees) {

            e.display();
        }
    }

    // UPDATE EMPLOYEE
    public void updateEmployee() {

        System.out.print("Enter Employee ID to Update: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Employee e : employees) {

            if (e.id == id) {

                System.out.print("Enter New Employee Name: ");
                e.name = sc.nextLine();

                System.out.print("Enter New Department: ");
                e.department = sc.nextLine();

                System.out.println("Employee Updated Successfully!");

                return;
            }
        }

        System.out.println("Employee Not Found!");
    }

    // DELETE EMPLOYEE
    public void deleteEmployee() {

        System.out.print("Enter Employee ID to Delete: ");
        int id = sc.nextInt();

        for (Employee e : employees) {

            if (e.id == id) {

                employees.remove(e);

                System.out.println("Employee Deleted Successfully!");

                return;
            }
        }

        System.out.println("Employee Not Found!");
    }
}