package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GroupTest {

    private Group group;
    private Student oleksandr;
    private Student vasya;
    private Student nastya;

    @BeforeEach
    void setUp() {
        group = new Group("IT-31");
        oleksandr = new Student("Александр", List.of(90, 85, 92));
        vasya     = new Student("Вася",      List.of(70, 75, 80));
        nastya    = new Student("Настя",     List.of(95, 98, 100));
    }

    // перевірка створення групи
    @Test
    void testGroupCreation() {
        assertEquals("IT-31", group.getName(), "назва групи повинна бути IT-31");
        assertTrue(group.getStudents().isEmpty(), "список студентів повинен бути порожнім");
        assertEquals(0, group.getStudentCount(), "кількість студентів повинна бути 0");
    }

    // перевірка додавання студента
    @Test
    void testAddStudent() {
        group.addStudent(oleksandr);
        assertEquals(1, group.getStudentCount(), "кількість студентів повинна бути 1");
        assertEquals("Александр", group.getStudents().get(0).getFullName(), "ім'я студента повинно бути Александр");
    }

    // перевірка винятку при null назві групи
    @Test
    void testGroupNullNameThrows() {
        assertThrows(IllegalArgumentException.class, () -> new Group(null), "повинен викидатись виняток при null назві групи");
    }

    // перевірка винятку при порожній назві групи
    @Test
    void testGroupBlankNameThrows() {
        assertThrows(IllegalArgumentException.class, () -> new Group("   "), "повинен викидатись виняток при порожній назві групи");
    }

    // перевірка винятку при додаванні null студента
    @Test
    void testAddNullStudentThrows() {
        assertThrows(IllegalArgumentException.class, () -> group.addStudent(null), "повинен викидатись виняток при додаванні null студента");
    }

    // перевірка видалення студента за ПІБ
    @Test
    void testRemoveStudentByName() {
        group.addStudent(oleksandr);
        group.addStudent(vasya);
        boolean removed = group.removeStudentByName("Александр");
        assertTrue(removed, "студент Александр повинен бути видалений");
        assertEquals(1, group.getStudentCount(), "кількість студентів повинна бути 1");
        assertEquals("Вася", group.getStudents().get(0).getFullName(), "залишитись повинен Вася");
    }

    // перевірка видалення неіснуючого студента
    @Test
    void testRemoveNonExistentStudent() {
        group.addStudent(oleksandr);
        boolean removed = group.removeStudentByName("Петро");
        assertFalse(removed, "повинно повертатись false якщо студента не знайдено");
        assertEquals(1, group.getStudentCount(), "кількість студентів не повинна змінитись");
    }

    // перевірка сортування за середньою оцінкою
    @Test
    void testSortByAverageExamGrade() {
        group.addStudent(oleksandr);
        group.addStudent(vasya);
        group.addStudent(nastya);

        List<Student> sorted = group.getStudentsSortedByAverageExamGrade();

        assertEquals("Настя",     sorted.get(0).getFullName(), "перший повинна бути Настя (~97.7)");
        assertEquals("Александр", sorted.get(1).getFullName(), "другий повинен бути Александр (~89.0)");
        assertEquals("Вася",      sorted.get(2).getFullName(), "третій повинен бути Вася (~75.0)");
    }
}