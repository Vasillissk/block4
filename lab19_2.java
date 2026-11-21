package block4;

import java.util.ArrayList;
import java.util.List;

class StudentNotFoundException extends Exception {
    public StudentNotFoundException(String message) {
        super(message);
    }
}

class EmptyStringException extends Exception {
    public EmptyStringException(String message) {
        super(message);
    }
}

class Student {
    String name;
    double gpa;

    public Student(String name, double gpa) {
        this.name = name;
        this.gpa = gpa;
    }

    @Override
    public String toString() {
        return name + " (GPA: " + gpa + ")";
    }
}

class LabClass {
    List<Student> students = new ArrayList<>();

    public void addStudent(Student s) {
        students.add(s);
    }

    public Student findStudent(String name) throws EmptyStringException, StudentNotFoundException {
        if (name == null || name.trim().isEmpty()) {
            throw new EmptyStringException("Поисковый запрос не может быть пустым!");
        }

        for (Student s : students) {
            if (s.name.equalsIgnoreCase(name)) {
                return s;
            }
        }
        throw new StudentNotFoundException("Студент с ФИО '" + name + "' не найден в базе.");
    }
}

public class lab19_2 {
    public static void main(String[] args) {
        LabClass lab = new LabClass();
        lab.addStudent(new Student("Иван Иванов", 4.5));
        lab.addStudent(new Student("Мария Петрова", 4.9));

        try {
            System.out.println("Ищем: " + lab.findStudent("Иван Иванов"));
            System.out.println("Ищем: " + lab.findStudent("Петр Сидоров"));
        } catch (EmptyStringException | StudentNotFoundException e) {
            System.out.println("Поймано исключение: " + e.getMessage());
        }
    }
}