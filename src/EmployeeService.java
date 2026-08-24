import java.util.ArrayList;
public class EmployeeService {
    ArrayList<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }
    public boolean isEmployeeExists(int id) {
        for (Employee emp : employees) {
            if (emp.getEmployeeId() == id) {
                return true;
            }
        }
        return false;
    }

    public void viewEmployees(){
        if (employees.isEmpty()) {
            System.out.println("No employees found");
        } else {
            System.out.println("\n===== Employee List =====");
            for (Employee emp : employees) {
                emp.displayEmployee();
                System.out.println();
            }
        }
    }
    public Employee searchEmployee(int id) {
        for (Employee emp : employees) {
            if (emp.employeeId == id) {
                return emp;
            }
        }
        return null;
    }
    public int getEmployeeCount() {
        return employees.size();
    }
    public boolean deleteEmployee(int id) {
        for(int i = 0;i < employees.size(); i++) {
            if (employees.get(i).employeeId == id) {
                employees.remove(i);
                return true;
            }
        }
        return false;
    }
    public boolean updateEmployee(int id, String name, int age, String department, double salary) {
        for (Employee emp : employees ) {
            if (emp.employeeId == id) {
                emp.name = name;
                emp.age = age;
                emp.department = department;
                emp.salary =  salary;
                return  true;
            }
        }
        return false;
    }

    public void loadEmployee(Employee employee) {

        employees.add(employee);
    }
    public ArrayList<Employee> getEmployees() {

        return employees;
    }


}