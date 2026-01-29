package Question2;

@FunctionalInterface
interface Calculator {
    int calculate(int a, int b);
}

// Maths operations
class MathOperations {

    // Instance method: Addition
    public int add(int a, int b) {
        return a + b;
    }

    // Instance method: Subtraction
    public int subtract(int a, int b) {
        return a - b;
    }

    // Static method: Multiplication
    public static int multiply(int a, int b) {
        return a * b;
    }
}
public class MethodReference {


        public static void main(String[] args) {

            MathOperations operations = new MathOperations();

            Calculator addRef = operations::add;
            System.out.println("Addition: " + addRef.calculate(10, 5));

            Calculator subRef = operations::subtract;
            System.out.println("subtract: " + subRef.calculate(10, 5));

            // Static method reference - Multiply
            Calculator mulRef = MathOperations::multiply;
            System.out.println("Multiply: " + mulRef.calculate(10, 5));
        }


}
