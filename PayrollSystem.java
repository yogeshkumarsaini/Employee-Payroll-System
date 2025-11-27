import java.util.*;

public class PayrollSystem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Employee> employeeList = new ArrayList<>();

        while (true) {
            System.out.println("\n==== Employee Payroll System ====");
            System.out.println("1. Add Employee");
            System.out.println("2. Show All Payslips");
            System.out.println("3. Exit");
            System.out.print("Enter option: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();

                    sc.nextLine(); // Clear buffer
                    System.out.print("Enter Employee Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Basic Salary: ");
                    double salary = sc.nextDouble();

                    Employee emp = new Employee(id, name, salary);
                    employeeList.add(emp);

                    System.out.println("Employee added successfully!");
                    break;

                case 2:
                    if (employeeList.isEmpty()) {
                        System.out.println("No employees found!");
                    } else {
                        for (Employee e : employeeList) {
                            e.printPayslip();
                        }
                    }
                    break;

                case 3:
                    System.out.println("Exiting... Thank you!");
                    System.exit(0);

                default:
                    System.out.println("Invalid option! Try again.");
            }
        }
    }
}
