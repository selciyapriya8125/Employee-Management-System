import java.io.File;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        //Used to get input from the user through Scanner
        Scanner scanner = new Scanner(System.in);
        EmployeeDAO dao = new EmployeeDAO();
        EmployeeService service = new EmployeeService();
        FileManager.loadEmployees(service);
        int choice;
        while (true) {

            System.out.println("===== Employee Management System =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employee");
            System.out.println("3. Search Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Update Employee");
            System.out.println("6. Count Employees");
            System.out.println("7. Exit");

            System.out.println("Enter your choice:");

            choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    int employeeId;
                    while (true) {
                        try {
                            System.out.print("Enter Employee ID:");
                            employeeId = scanner.nextInt();
                            scanner.nextLine();

                            if(service.isEmployeeExists(employeeId)) {
                                System.out.println("Employee ID already exists.");
                                continue;
                            }
                            break;
                        } catch (Exception e) {
                            System.out.println("Invalid ID! Please enter numbers only.");
                            scanner.nextLine();
                        }
                    }

                    String name;
                    while (true) {
                        System.out.print("Enter Name:");
                        name = scanner.nextLine();
                        if (!name.trim().isEmpty()) {
                            break;
                        }
                        System.out.println("Name cannot be empty.");
                    }

                    int age;
                    while(true) {
                        try {
                            System.out.print("Enter age:");
                            age = scanner.nextInt();
                            scanner.nextLine();
                            if (age <=0) {
                                System.out.println("Age must be greater than 0.");
                                continue;
                            }
                            break;
                        } catch (Exception e) {
                            System.out.println("Invalid Age! Please enter numbers only.");
                            scanner.nextLine();
                        }
                    }

                    String department;
                    while (true) {
                        System.out.print("Enter Department:");
                        department = scanner.nextLine();
                        if (!department.trim().isEmpty()) {
                            break;
                        }
                        System.out.println("Department cannot be empty.");
                    }

                    double salary;
                    while(true) {
                        try {
                            System.out.println("Enter Salary:");
                            salary = scanner.nextDouble();
                            scanner.nextLine();
                            if (salary < 0) {
                                System.out.println("Salary cannot be negative.");
                                continue;
                            }
                            break;
                        } catch (Exception e) {
                            System.out.println("Invalid Salary! Please enter numbers only.");
                            scanner.nextLine();
                        }
                    }
                    Employee employee = new Employee(employeeId, name, age, department, salary);
                    dao.addEmployee(employee);
                    FileManager.saveEmployee(employee);
                    break;
                case 2:
                    dao.viewEmployees();
                    break;
                case 3:
                    System.out.println("Enter Employee ID to search:");
                    int searchId = scanner.nextInt();
                    Employee emp = dao.searchEmployee(searchId);
                    if (emp != null) {
                        emp.displayEmployee();
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;
                case 4:
                    System.out.println("Enter Employee ID to delete:");
                    int deleteId = scanner.nextInt();
                    scanner.nextLine();
                    if (dao.deleteEmployee(deleteId)) {
                        System.out.println("Employee deleted successfully!");
                    } else  {
                        System.out.println("Employee not found");
                    }
                    FileManager.saveAllEmployees(service);
                    break;
                case 5:
                    System.out.println("Enter Employee ID to update:");
                    int updateId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter New Name:");
                    String updateName = scanner.nextLine();

                    System.out.print("Enter New Age:");
                    int updateAge = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter New Department:");
                    String updateDepartment = scanner.nextLine();

                    System.out.print("Enter New Salary:");
                    double updateSalary = scanner.nextDouble();
                    scanner.nextLine();

                    Employee updatedEmployee = new Employee(updateId, updateName, updateAge, updateDepartment, updateSalary);
                    dao.updateEmployee(updatedEmployee);
                    break;
                case 6:
                    System.out.println("Total employees: " + dao.getEmployeeCount());
                    break;
                case 7:
                    System.out.println("Thank you!Visit Again.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid Choice");
            }


        }
    }
}