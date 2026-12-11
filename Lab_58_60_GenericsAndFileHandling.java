import java.io.*;
import java.util.*;

// Simple Generic Box<T> class
class Box<T> {
    private T item;

    public void store(T item) {
        this.item = item;
    }

    public T get() {
        return item;
    }
}

class FileStudent {
    int id;
    String name;
    double marks;

    FileStudent(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public String toCSV() {
        return id + "," + name + "," + marks;
    }
}

public class Lab_58_60_GenericsAndFileHandling {
    public static void main(String[] args) {
        // Part 1: Generic Box demonstration
        Box<String> strBox = new Box<>();
        strBox.store("Java Generics");
        System.out.println("String Box: " + strBox.get());

        Box<Integer> intBox = new Box<>();
        intBox.store(100);
        System.out.println("Integer Box: " + intBox.get());

        // Part 2: File Handling + Collections Integration
        String inputFile = "students_input.csv";
        String outputFile = "students_updated.csv";
        ArrayList<FileStudent> list = new ArrayList<>();

        // Create sample input file first so program runs out-of-the-box
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(inputFile))) {
            bw.write("101,Aman,80.0\n");
            bw.write("102,Riya,90.0\n");
        } catch (IOException e) {
            System.err.println("Could not create input file: " + e.getMessage());
        }

        // Read, validate, parse, and store into ArrayList
        try (BufferedReader br = new BufferedReader(new FileReader(inputFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    int id = Integer.parseInt(parts[0].trim());
                    String name = parts[1].trim();
                    double marks = Double.parseDouble(parts[2].trim());
                    list.add(new FileStudent(id, name, marks));
                }
            }
        } catch (IOException e) {
            System.err.println("Could not read input file: " + e.getMessage());
        }

        // Perform simple update (+5 bonus marks to ID 101)
        for (FileStudent s : list) {
            if (s.id == 101) {
                s.marks += 5.0;
            }
        }

        // Write updated records to new file
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(outputFile))) {
            for (FileStudent s : list) {
                bw.write(s.toCSV());
                bw.newLine();
            }
            System.out.println("Updated records written to " + outputFile);
        } catch (IOException e) {
            System.err.println("Could not write output file: " + e.getMessage());
        }
    }
}
