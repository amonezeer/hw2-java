package org.example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Group {
    private String name;
    private List<Student> students = new ArrayList<>();

    public Group(String name) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Group name cannot be null or empty");
        this.name = name;
    }

    public String getName() { return name; }

    public void addStudent(Student student) {
        if (student == null)
            throw new IllegalArgumentException("Student cannot be null");
        students.add(student);
    }

    public boolean removeStudentByName(String fullName) {
        return students.removeIf(s -> s.getFullName().equals(fullName));
    }

    public List<Student> getStudents() { return new ArrayList<>(students); }

    public int getStudentCount() { return students.size(); }

    public List<Student> getStudentsSortedByAverageExamGrade() {
        List<Student> sorted = new ArrayList<>(students);
        sorted.sort(Comparator.comparingDouble(Student::getAverageExamGrade).reversed());
        return sorted;
    }
}