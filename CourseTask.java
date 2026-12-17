package system_desing;

class Course {
    private String courseName;
    private int capacity;
    private Student[] students;
    private int count;

    public Course(String courseName, int capacity) {
        this.courseName = courseName;
        this.capacity = capacity;
        this.students = new Student[capacity];
    }

    public String getCourseName() { return courseName; }

    boolean registerStudent(Student student) {
        if (student == null || count >= capacity) return false;
        for (int i = 0; i < count; i++) {
            if (students[i].getId() == student.getId()) {
                System.out.println("Duplicate ID " + student.getId() + " in " + courseName);
                return false;
            }
        }
        students[count++] = student;
        return true;
    }

    public void showStudents() {
        System.out.println(courseName + ":");
        for (int i = 0; i < count; i++) {
            System.out.println("  ID=" + students[i].getId() + ", Name=" + students[i].getName());
        }
    }
}

class Student {
    private String name;
    private int id;

    public Student(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() { return name; }
    public int getId() { return id; }

    public void enroll(Course course) {
        if (course != null && course.registerStudent(this)) {
            System.out.println(name + " enrolled in " + course.getCourseName());
        }
    }
}

public class CourseTask {
    public static void main(String[] args) {
        Student s1 = new Student("Ani", 1);
        Student s2 = new Student("Aram", 2);
        Student s3 = new Student("Nare", 3);
        Student s4 = new Student("David", 4);
        Student s5 = new Student("Mariam", 5);
        Student s6 = new Student("DuplicateAni", 1);

        Course c1 = new Course("Java OOP", 5);
        Course c2 = new Course("Algorithms", 5);

        s1.enroll(c1);
        s2.enroll(c1);
        s3.enroll(c1);
        s6.enroll(c1); // կմերժվի՝ նույն ID (1)

        s2.enroll(c2);
        s4.enroll(c2);
        s5.enroll(c2);
        s6.enroll(c2);

        c1.showStudents();
        c2.showStudents();
    }
}
