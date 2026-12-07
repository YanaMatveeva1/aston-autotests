package lesson6;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class Lesson6Homework {

    // Удаление студентов со средним баллом меньше 3
    public static void removeStudents(Set<Student> students) {
        Iterator<Student> iterator = students.iterator();

        while (iterator.hasNext()) {
            Student student = iterator.next();

            if (student.getAverageGrade() < 3) {
                iterator.remove();
            }
        }
    }

    // Перевод студентов на следующий курс
    public static void promoteStudents(Set<Student> students) {
        for (Student student : students) {
            if (student.getAverageGrade() >= 3) {
                student.setCourse(student.getCourse() + 1);
            }
        }
    }

    // Вывод студентов указанного курса
    public static void printStudents(Set<Student> students, int course) {
        for (Student student : students) {
            if (student.getCourse() == course) {
                System.out.println(student.getName());
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("--- Задание 1 ---");

        Set<Student> students = new HashSet<>();

        students.add(new Student("Анна", "QA-1", 1, List.of(4, 5, 3)));
        students.add(new Student("Иван", "QA-1", 1, List.of(2, 3, 2)));
        students.add(new Student("Мария", "QA-2", 2, List.of(3, 3, 3)));

        System.out.println("Количество студентов до удаления: " + students.size());

        removeStudents(students);

        System.out.println("Количество студентов после удаления: " + students.size());

        promoteStudents(students);

        System.out.println("Студенты 2 курса:");
        printStudents(students, 2);

        System.out.println("Студенты 3 курса:");
        printStudents(students, 3);

        System.out.println("--- Задание 2 ---");

        PhoneBook phoneBook = new PhoneBook();

        phoneBook.add("Иванов", "111-11-11");
        phoneBook.add("Петров", "222-22-22");
        phoneBook.add("Иванов", "333-33-33");

        System.out.println("Иванов: " + phoneBook.get("Иванов"));
        System.out.println("Петров: " + phoneBook.get("Петров"));
        System.out.println("Сидоров: " + phoneBook.get("Сидоров"));
    }
}
