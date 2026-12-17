package inheritance_homework;

class SuperClass {
    String message = "Hello SuperClass class ";
}

class SubClass extends SuperClass {
    String message = "Hello SubClass  class";

    public void printBothMessages() {
        System.out.println(super.message);
        System.out.println(this.message);
    }
}

public class SuperSubTask {
    public static void main(String[] args) {
        SubClass obj = new SubClass();
        obj.printBothMessages();
    }
}
