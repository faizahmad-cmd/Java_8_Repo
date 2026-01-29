package Question4;


@FunctionalInterface
interface MyInterface {
    Student getStudent(String name);
}

class Student {
    Student(String name) {
        System.out.println("Student name: " + name);
    }
}




public class ConstructorReference {
    public static void main(String[] args) {

        // Constructor reference
        MyInterface ref = Student::new;

        ref.getStudent("Faiz Ahmad");
    }
}
