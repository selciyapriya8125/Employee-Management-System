import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
public class FileManager {
    public static void saveEmployee(Employee employee) {
        try {
            FileWriter writer = new FileWriter("employees.txt", true);
            writer.write(employee.getEmployeeId() + "," + employee.getName() + "," + employee.getAge() + "," + employee.getDepartment() + "," + employee.getSalary() + "\n");
            writer.close();
        } catch (IOException e) {
            System.out.println("Error saving employee.");
         }
    }

    public static void loadEmployees(EmployeeService service) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("employees.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                int id = Integer.parseInt(data[0]);
                String name = data[1];
                int age = Integer.parseInt(data[2]);
                String department = data[3];
                double salary = Double.parseDouble(data[4]);

                Employee employee = new Employee(id, name,age,department,salary);
                service.loadEmployee(employee);
                }
            reader.close();
            } catch (IOException e) {
            System.out.println("No employee data found.");
        }
    }

    public static void saveAllEmployees(EmployeeService service) {
        try {
            FileWriter writer = new FileWriter("employees.txt");
            for (Employee employee : service.getEmployees()) {
                writer.write(employee.getEmployeeId() + "," + employee.getName() + "," + employee.getAge() + "," + employee.getDepartment() + "," + employee.getSalary() + "\n");
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Error updating employee file.");
        }
    }
}
