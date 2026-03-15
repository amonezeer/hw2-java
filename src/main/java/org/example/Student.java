package org.example;

import java.util.List;

public class Student {
    private String fullName;
    private List<Integer> examGrades;

    public Student(String fullName, List<Integer> examGrades) {
        if (fullName == null || fullName.isBlank())
            throw new IllegalArgumentException("Full name cannot be null or empty");
        if (examGrades == null)
            throw new IllegalArgumentException("Exam grades cannot be null");
        this.fullName = fullName;
        this.examGrades = examGrades;
    }

    public String getFullName() { return fullName; }

    public List<Integer> getExamGrades() { return examGrades; }

    public double getAverageExamGrade() {
        if (examGrades.isEmpty()) return 0.0;
        return examGrades.stream().mapToInt(Integer::intValue).average().orElse(0.0);
    }
}