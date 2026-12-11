import java.util.*;

// Simple Student class
class Student {
    int rollNo;
    String name;
    double marks;

    Student(int rollNo, String name, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "RollNo: " + rollNo + ", Name: " + name + ", Marks: " + marks;
    }
}

public class Lab_01_03_CollectionsRecordManager {
    public static void main(String[] args) {
        // ArrayList to store all student records
        ArrayList<Student> studentList = new ArrayList<>();
        // HashSet to ensure unique student IDs
        HashSet<Integer> uniqueIds = new HashSet<>();
        // HashMap for fast ID-based searching
        HashMap<Integer, Student> studentMap = new HashMap<>();

        // 1. ADD students
        addStudent(new Student(101, "Aman", 85.5), studentList, uniqueIds, studentMap);
        addStudent(new Student(102, "Riya", 92.0), studentList, uniqueIds, studentMap);
        addStudent(new Student(103, "Kabir", 78.0), studentList, uniqueIds, studentMap);
        addStudent(new Student(101, "Duplicate", 60.0), studentList, uniqueIds, studentMap); // Rejected

        // 2. DISPLAY all students
        System.out.println("--- All Students ---");
        for (Student s : studentList) {
            System.out.println(s);
        }

        // 3. SEARCH by ID using HashMap
        System.out.println("\n--- Search RollNo 102 ---");
        System.out.println(studentMap.get(102));

        // 4. UPDATE marks
        if (studentMap.containsKey(103)) {
            studentMap.get(103).marks = 88.0;
            System.out.println("\nUpdated RollNo 103 marks to 88.0");
        }

        // 5. SORT by marks using Comparator (Descending order)
        studentList.sort((s1, s2) -> Double.compare(s2.marks, s1.marks));
        System.out.println("\n--- Sorted by Marks (Highest First) ---");
        for (Student s : studentList) {
            System.out.println(s);
        }

        // 6. DELETE student
        Student removed = studentMap.remove(101);
        if (removed != null) {
            studentList.remove(removed);
            uniqueIds.remove(101);
            System.out.println("\nDeleted RollNo 101");
        }
    }

    static void addStudent(Student s, ArrayList<Student> list, HashSet<Integer> ids, HashMap<Integer, Student> map) {
        if (ids.add(s.rollNo)) { // returns false if ID already exists
            list.add(s);
            map.put(s.rollNo, s);
        } else {
            System.out.println("Duplicate ID ignored: " + s.rollNo);
        }
    }
}
