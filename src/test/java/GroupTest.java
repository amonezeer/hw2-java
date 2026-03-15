package org.example;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

// клас для тестування функціональності класу Group
@DisplayName("тести для класу Group")
class GroupTest {

    private Group group;
    private Student oleksandr;
    private Student vasya;
    private Student nastya;

    // ініціалізація перед кожним тестом
    @BeforeEach
    void setUp() {
        group = new Group("IT-31");
        oleksandr = new Student("Александр", List.of(90, 85, 92));
        vasya     = new Student("Вася",      List.of(70, 75, 80));
        nastya    = new Student("Настя",     List.of(95, 98, 100));
    }

    // перевірка створення групи
    @Test
    @DisplayName("перевірка створення групи з коректною назвою")
    void testGroupCreation() {
        assertAll("перевірка ініціалізації групи",
                () -> assertEquals("IT-31", group.getGroupName(), "назва групи має відповідати введеній"),
                () -> assertTrue(group.getStudents().isEmpty(), "список студентів має бути порожнім"),
                () -> assertEquals(0, group.getStudentCount(), "кількість студентів має бути 0"));
    }

    // перевірка додавання студента
    @Test
    @DisplayName("перевірка додавання студента до групи")
    void testAddStudent() {
        group.addStudent(oleksandr);
        assertAll("перевірка після додавання студента",
                () -> assertEquals(1, group.getStudentCount(), "кількість студентів має бути 1"),
                () -> assertEquals("Александр", group.getStudents().get(0).getFullName(),
                        "ім'я студента має бути Александр"),
                () -> assertFalse(group.getStudents().isEmpty(), "список студентів не має бути порожнім"));
    }

    // перевірка винятків при некоректній назві групи
    @Test
    @DisplayName("перевірка винятків при некоректній назві групи")
    void testInvalidGroupCreation() {
        assertAll("перевірка винятків при створенні групи",
                () -> assertThrows(IllegalArgumentException.class, () -> new Group(null),
                        "null назва має викликати виняток"),
                () -> assertThrows(IllegalArgumentException.class, () -> new Group(""),
                        "порожня назва має викликати виняток"),
                () -> assertThrows(IllegalArgumentException.class, () -> new Group("   "),
                        "назва з пробілів має викликати виняток"));
    }

    // перевірка винятку при додаванні null студента
    @Test
    @DisplayName("перевірка винятку при додаванні null студента")
    void testAddNullStudentThrows() {
        assertThrows(IllegalArgumentException.class, () -> group.addStudent(null),
                "null студент має викликати виняток");
        assertTrue(group.getStudents().isEmpty(), "список студентів має залишатися порожнім");
    }

    // перевірка видалення студента за ПІБ
    @Test
    @DisplayName("перевірка видалення студента за ПІБ")
    void testRemoveStudentByName() {
        group.addStudent(oleksandr);
        group.addStudent(vasya);
        boolean removed = group.removeStudentByName("Александр");
        assertAll("перевірка після видалення студента",
                () -> assertTrue(removed, "метод має повернути true при успішному видаленні"),
                () -> assertEquals(1, group.getStudentCount(), "кількість студентів має бути 1"),
                () -> assertEquals("Вася", group.getStudents().get(0).getFullName(),
                        "залишитись у групі має Вася"));
    }

    // перевірка видалення неіснуючого студента
    @Test
    @DisplayName("перевірка видалення студента якого немає в групі")
    void testRemoveNonExistentStudent() {
        group.addStudent(oleksandr);
        boolean removed = group.removeStudentByName("Петро");
        assertAll("перевірка після спроби видалення відсутнього студента",
                () -> assertFalse(removed, "метод має повернути false якщо студента не знайдено"),
                () -> assertEquals(1, group.getStudentCount(), "кількість студентів не має змінитися"));
    }

    // перевірка винятків при видаленні з некоректним ПІБ
    @ParameterizedTest
    @ValueSource(strings = { "", "   " })
    @DisplayName("перевірка винятків при некоректному ПІБ для видалення")
    void testRemoveByInvalidName(String invalidName) {
        assertThrows(IllegalArgumentException.class, () -> group.removeStudentByName(invalidName),
                "некоректне ПІБ має викликати виняток");
    }

    // перевірка сортування за середньою оцінкою за екзамени
    @Test
    @DisplayName("перевірка сортування студентів за середньою оцінкою за екзамени")
    void testSortByAverageExamGrade() {
        group.addStudent(oleksandr);
        group.addStudent(vasya);
        group.addStudent(nastya);

        List<Student> sorted = group.getStudentsSortedByAverageExamGrade();

        assertAll("перевірка порядку сортування",
                () -> assertEquals("Настя", sorted.get(0).getFullName(),
                        "перший має бути Настя (~97.7)"),
                () -> assertEquals("Александр", sorted.get(1).getFullName(),
                        "другий має бути Александр (~89.0)"),
                () -> assertEquals("Вася", sorted.get(2).getFullName(),
                        "третій має бути Вася (~75.0)"));
    }

    // вкладені тести для перевірки порожньої групи
    @Nested
    @DisplayName("тести для порожньої групи")
    class EmptyGroupTests {

        @Test
        @DisplayName("перевірка що група порожня після створення")
        void testGroupIsEmptyAfterCreation() {
            assertTrue(group.getStudents().isEmpty(), "група має бути порожньою після створення");
        }

        @Test
        @DisplayName("перевірка сортування порожньої групи")
        void testSortEmptyGroup() {
            List<Student> sorted = group.getStudentsSortedByAverageExamGrade();
            assertTrue(sorted.isEmpty(), "сортування порожньої групи має повертати порожній список");
        }
    }

    // перевірка часу виконання додавання студентів
    @Test
    @DisplayName("перевірка часу виконання при додаванні студентів")
    void testAddStudentPerformance() {
        assertTimeout(java.time.Duration.ofSeconds(1), () -> {
            Group largeGroup = new Group("TEST");
            for (int i = 0; i < 1000; i++) {
                largeGroup.addStudent(new Student("Студент " + i, List.of(10, 11, 12)));
            }
        }, "додавання 1000 студентів має виконуватися швидко");
    }
}
