package Question5;

import java.util.function.Predicate;

public class PredicateFunctionalInterface {
    public static void main(String[] args) {

        Predicate<Integer> predicate = n -> n > 10;
        System.out.println(predicate.test(15));
    }
}
