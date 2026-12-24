package java_Streams;

import java.util.Arrays;
import java.util.List;

class Student {
    String name;
    int marks;

    public Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    public String getName() {
        return this.name;
    }

    public int getMarks() {
        return this.marks;
    }
}

// splits a collection into multiple chunks and processes them concurrently.
public class ParallelStreamDemo {

    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
                new Student("Ajay", 88),
                new Student("Advik", 85),
                new Student("Swapnil", 55),
                new Student("Sandesh", 71),
                new Student("Vedant", 40),
                new Student("Yakshit", 65)
        );

        // Print the names and marks of students who scored at least 80.
        System.out.println("* Print the names and marks of students who scored at least 80. * \n");
        // Stream - Sequential approach
        students.stream().filter(stu -> stu.getMarks() >= 80).forEach(x -> System.out.println("Student " + x.getName() + " having a greater than 80 marks and their marks is: " + x.getMarks()));

        // Parallel Stream - creates a sub stream and process concurrently
        students.parallelStream().filter(stu -> stu.getMarks() >= 80).forEach(x -> System.out.println("Student " + x.getName() + " having a greater than 80 marks and their marks is: " + x.getMarks()));

        System.out.println("-------------------------------------------------------------------------------------------- \n");
        // Print the names and marks of students who scored below 80.
        System.out.println("* Print the names and marks of students who scored below 80. * \n");
        students.parallelStream().filter(stu -> stu.getMarks() < 80).forEach(x -> System.out.println("Student " + x.getName() + " having a lesser than 80 marks and their marks is: " + x.getMarks()));

        // Convert Stream into Parallel Stream
        System.out.println("\n * Convert Stream into Parallel Stream. * \n");
        students.stream().parallel().filter(stu -> stu.getMarks() < 80).limit(2).forEach(x -> System.out.println("Student " + x.getName() + " having a lesser than 80 marks and their marks is: " + x.getMarks()));
    }
}
