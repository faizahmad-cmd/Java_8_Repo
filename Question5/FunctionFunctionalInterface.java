package Question5;

import java.util.function.Function;

public class FunctionFunctionalInterface {
    public static void main(String[] args) {

        Function<String, Integer> function = s -> s.length();
        System.out.println(function.apply("FaizAhmad"));
    }
}
