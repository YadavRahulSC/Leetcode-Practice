package Stream;

import java.util.*;
import java.util.stream.Collectors;

class Employee {
    private String name;
    private String department;
    private double Salary;


    Employee(String name, String dept, double sal) {
        this.name = name;
        this.department = dept;
        this.Salary = sal;
    }

    public String get_dept() {
        return department;
    }

    public double get_sal() {
        return Salary;
    }

}


public class SQ5 {

    public static void main(String[] args) {
        List<Employee> emp = Arrays.asList(new Employee("Rahul", "IT", 60000
        ), new Employee("sneha", "HR", 50000), new Employee("Amit", "IT", 80000), new Employee("priya", "Finance", 70000), new Employee("Ravi", "HR", 55000));

        Map<String, Double> m = emp.stream().collect(Collectors.groupingBy(Employee::get_dept, Collectors.averagingDouble(Employee::get_sal)));

        System.out.println(m);
    }
}
