package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

// клас для управління групою студентів
public class Group {
    private String groupName;
    private final List<Student> students = new ArrayList<>();

    // конструктор для ініціалізації групи з назвою
    public Group(String groupName) {
        setGroupName(groupName);
    }

    // встановлення назви групи з валідацією
    public void setGroupName(String groupName) {
        if (groupName == null || groupName.trim().isEmpty())
            throw new IllegalArgumentException("назва групи не може бути порожньою");
        this.groupName = groupName.trim();
    }

    // отримання назви групи
    public String getGroupName() {
        return groupName;
    }

    // додавання студента до групи
    public void addStudent(Student student) {
        if (student == null)
            throw new IllegalArgumentException("студент не може бути null");
        students.add(student);
    }

    // видалення студента за ПІБ
    public boolean removeStudentByName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty())
            throw new IllegalArgumentException("ПІБ не може бути порожнім");
        return students.removeIf(s -> s.getFullName().equalsIgnoreCase(fullName.trim()));
    }

    // отримання незмінного списку студентів
    public List<Student> getStudents() {
        return Collections.unmodifiableList(students);
    }

    // отримання кількості студентів у групі
    public int getStudentCount() {
        return students.size();
    }

    // сортування студентів за середньою оцінкою за екзамени
    public List<Student> getStudentsSortedByAverageExamGrade() {
        return students.stream()
                .sorted(Comparator.comparingDouble(Student::getAverageExamGrade).reversed())
                .collect(Collectors.toList());
    }

    // порівняння об'єктів Group
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Group)) return false;
        Group g = (Group) o;
        return groupName.equals(g.groupName) && students.equals(g.students);
    }

    // генерація хеш-коду
    @Override
    public int hashCode() {
        return Objects.hash(groupName, students);
    }

    // форматування рядка для виведення інформації про групу
    @Override
    public String toString() {
        return "Група: " + groupName + "\nКількість студентів: " + students.size();
    }
}
