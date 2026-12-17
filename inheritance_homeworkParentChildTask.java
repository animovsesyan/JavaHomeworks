package inheritance_homework;

class Parent {
    public void showMessage() {
        System.out.println("Hello Parent class ");
    }
}

class Child extends Parent {
    @Override
    public void showMessage() {
        System.out.println("Hello Child class");
    }

    public void showParentMessage() {
        super.showMessage();
    }
}

public class ParentChildTask {
    public static void main(String[] args) {
        Child child = new Child();

        child.showParentMessage(); // տպում է Parent-ի հաղորդագրությունը
        child.showMessage();       // տպում է Child-ի override արված հաղորդագրությունը
    }
}
