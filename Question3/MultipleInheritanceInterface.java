package Question3;

interface InterfaceA {
    default void show() {
        System.out.println("Default method from InterfaceA");
    }
}

interface InterfaceB {
    default void show() {
        System.out.println("Default method from InterfaceB");
    }
}

class MyClass implements InterfaceA, InterfaceB {

    // Mandatory override to resolve ambiguity
    @Override
    public void show() {
        System.out.println("it is faiz ahmad own implementation");
    }
}
public class MultipleInheritanceInterface {

    public static void main(String[] args) {
        MyClass obj = new MyClass();
        obj.show();
    }


}
