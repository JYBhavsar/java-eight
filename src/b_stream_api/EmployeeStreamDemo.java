package b_stream_api;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class EmployeeStreamDemo {
    public static void main(String[] args) {

        //Employee class
        class Employee{
            private String name;
            private int salary;

            public Employee(String name, int salary){
                this.name = name;
                this.salary = salary;
            }

            public String getName() {
                return name;
            }

            public int getSalary() {
                return salary;
            }

            @Override
            public String toString() {
                return "Employee{" +
                        "name='" + name + '\'' +
                        ", salary=" + salary +
                        '}';
            }
        }

        List<Employee> employeeList = Arrays.asList(
                new Employee("Jay", 250000),
                new Employee("Amit", 75000),
                new Employee("Raj", 50000),
                new Employee("Priya", 190000),
                new Employee("Neha", 50000),
                new Employee("Karan", 85000),
                new Employee("Meera", 70000),
                new Employee("Ravi", 60000),
                new Employee("Ankit", 190000),
                new Employee("Sneha", 250000)
        );

        //sort by salary ascending
        employeeList.stream().sorted(Comparator.comparingInt(Employee::getSalary)).forEach(System.out::println);

        //sort by salary descending
        employeeList.stream().sorted(Comparator.comparingInt(Employee::getSalary).reversed()).forEach(System.out::println);

        //sort by salary then name
        employeeList.stream().sorted(Comparator.comparingInt(Employee::getSalary).thenComparing(Employee::getName)).forEach(System.out::println);
    }
}
