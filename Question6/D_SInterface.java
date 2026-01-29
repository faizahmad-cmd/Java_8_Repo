package Question6;


interface MyInterface {

    // Default method
    default void show() {
        System.out.println("Hi praveen this side");
    }

    // Static method
    static void display() {
        System.out.println("Hi faiz ahmad this side");
    }
}

class MyClass implements MyInterface {
}


public class D_SInterface {
    public static void main(String[] args) {

        MyClass obj = new MyClass();


        obj.show();

        // Access static method
        MyInterface.display();
    }
}
