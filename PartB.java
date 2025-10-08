package Package;

import java.util.*;
// import java.util.stream.*;

class Student {
    String name;
    double marks;

    Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return name + " | Marks: " + marks;
    }
}

public class PartB{
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
            new Student("Ravi", 80),
            new Student("Vedant", 70),
            new Student("Akash", 90),
            new Student("Akhil", 60)
        );

        System.out.println("Students with marks > 75 sorted by marks:");
        students.stream()
                .filter(s -> s.marks > 75)           
                .sorted(Comparator.comparingDouble(s -> s.marks)) 
                .map(s -> s.name)                   
                .forEach(System.out::println);       
    }
}
