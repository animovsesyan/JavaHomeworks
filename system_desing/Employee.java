package system_desing;

public class Employee {
    private String name;
    private double salary;

    public Employee(String name) {
        this(name, 1000.0);
    }

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public void printInfo() {
        System.out.println("Name: " + name + ", Salary: " + salary);
    }

    public static void main(String[] args) {
        Employee e1 = new Employee("Lilit");
        Employee e2 = new Employee("Tigran", 2500.0);

        e1.printInfo();
        e2.printInfo();
    }
}
