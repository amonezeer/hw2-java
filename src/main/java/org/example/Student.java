package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

// клас для управління даними студента
public class Student {
    private String fullName;
    private final List<Integer> examGrades;

    // конструктор для ініціалізації студента
    public Student(String fullName, List<Integer> examGrades) {
        setFullName(fullName);
        if (examGrades == null)
            throw new IllegalArgumentException("список оцінок не може бути null");
        this.examGrades = new ArrayList<>(examGrades);
    }

    // отримання ПІБ
    public String getFullName() {
        return fullName;
    }

    // встановлення ПІБ з валідацією
    public void setFullName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty())
            throw new IllegalArgumentException("ПІБ не може бути порожнім");
        this.fullName = fullName.trim();
    }

    // отримання незмінного списку оцінок за екзамени
    public List<Integer> getExamGrades() {
        return Collections.unmodifiableList(examGrades);
    }

    // обчислення середньої оцінки за екзамени
    public double getAverageExamGrade() {
        if (examGrades.isEmpty()) return 0.0;
        return examGrades.stream().mapToInt(Integer::intValue).average().orElse(0.0);
    }

    // порівняння об'єктів Student
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;
        Student s = (Student) o;
        return fullName.equals(s.fullName);
    }

    // генерація хеш-коду
    @Override
    public int hashCode() {
        return Objects.hash(fullName);
    }

    // форматування рядка для виведення інформації про студента
    @Override
    public String toString() {
        return "Студент: " + fullName +
                "\nОцінки за екзамени: " + (examGrades.isEmpty() ? "немає" : examGrades) +
                "\nСередня оцінка за екзамени: " + String.format("%.2f", getAverageExamGrade());
    }
}
