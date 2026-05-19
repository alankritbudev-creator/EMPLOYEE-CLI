import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmployeeManagement emp = new EmployeeManagement();

        int choice;

        do {

            System.out.println("\n===== Employee Management System =====");

            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");

            System.out.print("Enter Your Choice: ");

            choice = sc.nextInt();

            switch(choice) {

                case 1:
                    emp.addEmployee();
                    break;

                case 2:
                    emp.viewEmployees();
                    break;

                case 3:
                    emp.updateEmployee();
                    break;

                case 4:
                    emp.deleteEmployee();
                    break;

                case 5:
                    System.out.println("Program Exited");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while(choice != 5);

        sc.close();
    }
}