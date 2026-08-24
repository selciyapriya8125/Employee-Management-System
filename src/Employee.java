//Defining class and declaring variables with data type
public class Employee{
                int employeeId;
                String name;
                int age;
                String department;
                double salary;
//Defining Constructor
                public Employee(int employeeId, String name, int age, String department, double salary){
                    this.employeeId = employeeId;
                    this.name = name;
                    this.age = age;
                    this.department = department;
                    this.salary = salary;
                }
//To Display the class

                void displayEmployee(){
                    System.out.println("EmployeeID:" +employeeId);
                    System.out.println("Name:" +name);
                    System.out.println("Age:" +age);
                    System.out.println("Department:" +department);
                    System.out.println("Salary:" +salary);
                }

                public int getEmployeeId() {
                    return employeeId;
                }
                public String getName() {
                    return name;
                }
                public int getAge() {
                    return age;
                }
                public String getDepartment() {
                    return department;
                }
                public double getSalary() {
                    return salary;
                }

}

