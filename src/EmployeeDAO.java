import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
public class EmployeeDAO {
    //Add employee
    public void addEmployee(Employee employee) {
        String sql = "INSERT INTO employees (id, name, age, department, salary) VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, employee.getEmployeeId());
            statement.setString(2, employee.getName());
            statement.setInt(3, employee.getAge());
            statement.setString(4, employee.getDepartment());
            statement.setDouble(5, employee.getSalary());

            statement.executeUpdate();
            System.out.println("Employee added successfully!");
        } catch (SQLException e) {
            System.out.println("Failed to add employee.");
            e.printStackTrace();
        }
    }

    //View all employees
    public void viewEmployees() {
        String sql = "SELECT * FROM employees";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            if (!resultSet.isBeforeFirst()) {
                System.out.println("No employees found.");
                return;
            }
            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                int age = resultSet.getInt("age");
                String department = resultSet.getString("department");
                double salary = resultSet.getDouble("salary");

                System.out.println("ID:" + id + ", Name:" + name + ", Age:" + age + ", Department:" + department + ", Salary:" + salary);
            }
        } catch (SQLException e) {
            System.out.println("Failed to view employees.");
            e.printStackTrace();
        }
    }

    // Search employee by ID
    public Employee searchEmployee(int id) {
        String sql = "SELECT * FROM employees WHERE id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    Employee employee = new Employee(resultSet.getInt("id"),
                            resultSet.getString("name"),
                            resultSet.getInt("age"),
                            resultSet.getString("department"),
                            resultSet.getDouble("salary"));
                    return employee;
                } else {
                    return null;
                }
            }
        } catch (SQLException e) {
            System.out.println("Failed to search employee.");
            e.printStackTrace();
            return null;
        }
    }

    // Delete employee by ID
    public boolean deleteEmployee(int id) {
        String sql = "DELETE FROM employees WHERE id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            int rowsDeleted = statement.executeUpdate();
            if (rowsDeleted > 0) {
                return true;
            } else {
                return false;
            }
        } catch (SQLException e) {
            System.out.println("Failed to delete employee.");
            e.printStackTrace();
            return false;
        }
    }

    // Update employee
    public void updateEmployee(Employee employee) {
        String sql = "UPDATE employees SET name = ?, age = ?, department = ?, salary = ? WHERE id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, employee.getName());
            statement.setInt(2, employee.getAge());
            statement.setString(3, employee.getDepartment());
            statement.setDouble(4, employee.getSalary());
            statement.setInt(5, employee.getEmployeeId());

            int rowsUpdated = statement.executeUpdate();

            if (rowsUpdated > 0) {
                System.out.println("Employee updated successfully!");
            } else {
                System.out.println("Employee not found.");
            }
        } catch (SQLException e) {
            System.out.println("Failed to update employee.");
            e.printStackTrace();
        }
    }

    // Get total number of employees
    public int getEmployeeCount() {
        String sql = "SELECT COUNT(*) FROM employees";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            resultSet.next();
            return resultSet.getInt(1);
        } catch (SQLException e) {
            System.out.println("Failed to get employee count.");
            e.printStackTrace();
        }
        return 0;
    }

}


