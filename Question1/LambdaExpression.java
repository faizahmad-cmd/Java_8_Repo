package Question1;

// 1. Check whether first number is greater than second
@FunctionalInterface
interface GreaterCheckElement {
    boolean isGreater(int a, int b);
}

//  Increment number by 1
@FunctionalInterface
interface IncrementValueByOne {
    int incrementByOne(int a);
}

//  Concatenation of two string
@FunctionalInterface
interface StringConcat {
    String concat(String s1, String s2);
}

//  Convert string to uppercase
@FunctionalInterface
interface ToUpperCase {
    String convert(String s);
}


public class LambdaExpression {
    public static void main(String[] args) {

        // Lambda to check greater number
        GreaterCheckElement greaterCheck = (a, b) -> a > b;
        System.out.println("Is 10 greater than 5? " + greaterCheck.isGreater(10, 5));

        //  Lambda to increment number
        IncrementValueByOne increment = a -> a + 1;
        System.out.println("Incremented value of 7: " + increment.incrementByOne(7));

        //  Lambda for string concatenation
        StringConcat stringConcat = (s1, s2) -> s1 + s2;
        System.out.println("Concatenated String: " + stringConcat.concat("Hello ", "World"));

        //  Lambda to convert string to uppercase
        ToUpperCase toUpperCase = s -> s.toUpperCase();
        System.out.println("Uppercase String: " + toUpperCase.convert("java lambda"));
    }
}
