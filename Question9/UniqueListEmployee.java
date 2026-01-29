package Question9;


import java.util.*;
import java.util.stream.Collectors;

class Employee {
    String fullName;
    int salary;
    String city;

    Employee(String fullName, int salary, String city) {
        this.fullName = fullName;
        this.salary = salary;
        this.city = city;
    }

    public String getFullName() {
        return fullName;
    }

    public int getSalary() {
        return salary;
    }

    public String getCity() {
        return city;
    }
}

public class UniqueListEmployee {
    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee("Faiz Ahmad", 4000, "delhi"),

                new Employee("praveen Kumar", 3000, "delhi"),
                new Employee("Shankar Bishwas", 4500, "delhi"),
                new Employee("Himanshu Sharma", 6000, "delhi"),

                new Employee("Ritesh Yadav", 2000, "mumbai")
        );

        List<String> uniqueFirstNames =
                employees.stream()
                        .filter(e -> e.getSalary() < 5000)
                        .filter(e -> e.getCity().equalsIgnoreCase("delhi"))
                        .map(e -> e.getFullName().split(" ")[0]) // extract first name
                        .distinct()
                        .collect(Collectors.toList());

        System.out.println(uniqueFirstNames);
    }
}
