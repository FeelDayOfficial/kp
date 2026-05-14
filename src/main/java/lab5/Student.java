package lab5;

import java.util.Objects;

// Модель студента
public class Student implements Comparable<Student> {

    private int id;
    private String name;
    private int grade;

    public Student(int id, String name, int grade) {
        this.id = id;
        this.name = name;
        this.grade = grade;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getGrade() { return grade; }

    // Природне сортування за оцінкою (grade)
    @Override
    public int compareTo(Student other) {
        return Integer.compare(this.grade, other.grade);
    }

    // Унікальність визначається по id
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;
        Student s = (Student) o;
        return id == s.id;
    }

    // hashCode теж базується на id
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", grade=" + grade +
                '}';
    }
}