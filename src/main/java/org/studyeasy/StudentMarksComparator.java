package org.studyeasy;

import java.util.Comparator;

/**
 * Comparator for sorting students by marks
 */
public class StudentMarksComparator implements Comparator<Student> {

    @Override
    public int compare(Student s1, Student s2) {
        return Double.compare(s1.getMarks(), s2.getMarks());
    }
}
