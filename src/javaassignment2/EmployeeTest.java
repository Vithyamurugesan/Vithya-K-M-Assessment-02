package javaassignment2;

class Employee {
    int employeeId;
    String name;
    String designation;
    double salary;
    Employee(int employeeId, String name, String designation, double salary) {
        this.employeeId = employeeId;
        this.name = name;
        this.designation = designation;
        this.salary = salary;
    }
    void displayInfo() {
        System.out.println("Employee Id : " + employeeId);
        System.out.println("Name : " + name);
        System.out.println("Designation : " + designation);
        System.out.println("Salary : " + salary);
    }
    void increaseSalary(double percentage) {
        salary = salary + (salary * percentage / 100);
        System.out.println("Salary increased by " + percentage + "%");
    }
    void increaseSalary(double percentage, double bonus) {
        salary = salary + (salary * percentage / 100) + bonus;
        System.out.println("Salary increased by " + percentage + "% with bonus " + bonus);
    }
}
public class EmployeeTest {
    public static void main(String[] args) {
        Employee e1 = new Employee(101, "John", "Manager", 50000);
        System.out.println("Employee Details:");
        e1.displayInfo();

        System.out.println("After Percentage Increase:");
        e1.increaseSalary(10);
        e1.displayInfo();

        System.out.println("After Percentage Increase and Bonus:");
        e1.increaseSalary(10, 5000);
        e1.displayInfo();
    }
}
