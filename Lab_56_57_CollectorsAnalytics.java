import java.util.*;
import java.util.stream.*;

class StudentRecord {
    String name;
    String dept;
    double marks;

    StudentRecord(String name, String dept, double marks) {
        this.name = name;
        this.dept = dept;
        this.marks = marks;
    }

    public String getName() { return name; }
    public String getDept() { return dept; }
    public double getMarks() { return marks; }

    @Override
    public String toString() { return name + "(" + marks + ")"; }
}

public class Lab_56_57_CollectorsAnalytics {
    public static void main(String[] args) {
        List<StudentRecord> students = Arrays.asList(
            new StudentRecord("Aarav", "CSE", 85),
            new StudentRecord("Diya", "ECE", 92),
            new StudentRecord("Rohan", "CSE", 35),
            new StudentRecord("Meera", "ECE", 78)
        );

        // 1. toList() and toSet()
        Set<String> deptsSet = students.stream().map(StudentRecord::getDept).collect(Collectors.toSet());

        // 2. joining()
        String joinedNames = students.stream().map(StudentRecord::getName).collect(Collectors.joining(", "));
        System.out.println("All Students: " + joinedNames);
        System.out.println("Departments: " + deptsSet);

        // 3. groupingBy() Department
        Map<String, List<StudentRecord>> byDept = students.stream()
                .collect(Collectors.groupingBy(StudentRecord::getDept));
        System.out.println("Grouped by Dept: " + byDept);

        // 4. partitioningBy() Pass (>= 40) vs Fail (< 40)
        Map<Boolean, List<StudentRecord>> passFail = students.stream()
                .collect(Collectors.partitioningBy(s -> s.getMarks() >= 40));
        System.out.println("Pass/Fail Partition: " + passFail);

        // 5. counting() and summarizingDouble()
        long total = students.stream().collect(Collectors.counting());
        DoubleSummaryStatistics stats = students.stream()
                .collect(Collectors.summarizingDouble(StudentRecord::getMarks));

        System.out.println("Total: " + total + " | Avg: " + stats.getAverage() +
                           " | Min: " + stats.getMin() + " | Max: " + stats.getMax());
    }
}
