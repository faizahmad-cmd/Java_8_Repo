package Question5;

import java.util.function.Consumer;

public class ConsumerFunctionalInterface {
    public static void main(String[] args) {

        Consumer<String> consumer = s -> System.out.println(s);
        consumer.accept("Faiz Ahmad");
    }
}
