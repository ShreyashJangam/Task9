package org.studyeasy;

import java.util.*;

/**
 * Student Management System
 * Demonstrates Java Collections Framework
 */
public class StudentManagementApp {

    public static void main(String[] args) {

        // 1. Store students in ArrayList
        List<Student> students = new ArrayList<>();

        students.add(new Student(101, "Shreyash", 85.5));
        students.add(new Student(102, "Amit", 78.0));
        students.add(new Student(103, "Rohit", 92.0));
        students.add(new Student(101, "Shreyash", 85.5)); // duplicate

        // 2. Remove duplicates using Set
        Set<Student> uniqueStudents = new HashSet<>(students);

        // Convert back to ArrayList
        students = new ArrayList<>(uniqueStudents);

        // 3. HashMap for fast lookup by ID
        Map<Integer, Student> studentMap = new HashMap<>();
        for (Student s : students) {
            studentMap.put(s.getId(), s);
        }

        // 4. Sort by name
        students.sort(new StudentNameComparator());

        System.out.println("---- Students Sorted by Name ----");
        printStudents(students);

        // 5. Sort by marks
        students.sort(new StudentMarksComparator());

        System.out.println("\n---- Students Sorted by Marks ----");
        printStudents(students);

        // 6. Fast lookup using HashMap
        System.out.println("\n---- Lookup Student (ID: 103) ----");
        Student student = studentMap.get(103);
        System.out.println(student.getName() + " | Marks: " + student.getMarks());
    }

    /**
     * Formatted student report
     */
    private static void printStudents(List<Student> students) {
        for (Student s : students) {
            System.out.printf("ID: %d | Name: %-10s | Marks: %.2f%n",
                    s.getId(), s.getName(), s.getMarks());
        }
    }
}
