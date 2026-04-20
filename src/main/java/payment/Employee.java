package payment;

import java.util.*;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;


// Spec driven development - openspec
// opencode
class Employee {
    private int id;
    private String name;
    private String department;
    private double salary;

    public Employee(int id, String name,
                    String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return name + " - " + department + " - " + salary;
    }

    static void main() {
        List<Integer> numbers =
                Arrays.asList(1, 2, 3, 2, 4, 5, 1, 6);
        // find dup.
        IO.println(
                numbers.stream()
                        .collect(Collectors.groupingBy(
                                Function.identity(),
                                Collectors.counting()
                        )).entrySet()
                        .stream()
                        .filter(entry -> entry.getValue() > 1)
                        .map(Map.Entry::getKey)
                        .toList()
        );

        // Find first non-repeating character
        String str = "swiss";
        IO.println(
                str.chars()
                        .mapToObj(c -> (char) c)
                        .collect(Collectors.groupingBy(
                                Function.identity(),
                                Collectors.counting()
                        )).entrySet()
                        .stream().filter(entry -> entry.getValue() == 1)
                        .findFirst()
                        .orElse(null)


        );


        List<Employee> employees = Arrays.asList(
                new Employee(1, "Ali", "IT", 60000),
                new Employee(2, "Ahmed", "HR", 40000),
                new Employee(3, "Sara", "IT", 75000),
                new Employee(4, "John", "HR", 45000),
                new Employee(5, "David", "Finance", 55000)
        );

        // group employees by department
        IO.println(employees.stream().collect(
                Collectors.groupingBy(
                        Employee::getDepartment
                )));

        // Find highest-paid employee in each department
        Map<String, Employee> result =
                employees.stream()
                        .collect(Collectors.toMap(
                                Employee::getDepartment,
                                Function.identity(),
                                BinaryOperator.maxBy(
                                        Comparator.comparingDouble(
                                                Employee::getSalary
                                        )
                                )
                        ));

        IO.println(result);

        // Sort employees by salary
        IO.println(employees.stream().sorted(
                Comparator.comparingDouble(Employee::getSalary)
        ).toList());

        IO.println(employees.stream().sorted(
                Comparator.comparingDouble(Employee::getSalary).reversed()
        ).toList());

        // want to convert employees into a Map where employee ID is the key.
        IO.println(
                employees.stream()
                        .collect(Collectors.toMap(
                                        Employee::getId,
                                        Function.identity()
                                )
                        )
        );


        // Count character frequency
        String str1 = "banana";
        IO.println(str1.chars().mapToObj(i -> (char) i)
                .collect(
                        Collectors.groupingBy(
                                Function.identity(),
                                Collectors.counting()
                        )
                ));

        // Count word frequency
        String sentence = "java spring java hibernate spring java";
        IO.println(Arrays.stream(sentence.split("\\s+"))
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                )));


        // find 2nd highest
        List<Integer> n1 =
                Arrays.asList(10, 20, 30, 40, 40, 50);

        IO.println(n1.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElse(-1));










        List<Integer> n2 =
                Arrays.asList(1, 2, 3, 2, 4, 5, 1, 6);

        // find duplicates
        IO.println(
                n2.stream()
                        .collect(Collectors.groupingBy(
                                Function.identity(),
                                Collectors.counting()
                        ))
        );

        IO.println(n2.stream().reduce(0, Integer::sum));
        IO.println(employees.stream().map(Employee::getSalary).reduce(0.0, Double::sum));


        Map<String, Integer> map1 = Map.of("IT", 50000, "HR", 40000);
        Map<String, Integer> map2 = Map.of("IT", 60000, "Finance", 55000);
        Stream.concat(
                map1.entrySet().stream(),
                map2.entrySet().stream()
        ).collect(Collectors.toMap(
                Map.Entry::getKey,
                Map.Entry::getValue,
                Integer::sum
        ));


        IO.println(Stream.concat(
                map1.entrySet().stream(),
                map2.entrySet().stream()
        ).collect(Collectors.groupingBy(
                Map.Entry::getKey
        )));
    }
}
