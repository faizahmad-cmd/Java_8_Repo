package Question8;

import java.util.Optional;

public class OptionClass {
    public static void main(String[] args) {

        String name = "Faiz Ahmad";

        // Creating Optional object
        Optional<String> optional = Optional.ofNullable(name);

        // Check if value is present
        if (optional.isPresent()) {
            System.out.println("Value: " + optional.get());
        }

        // orElse method
        String result = Optional.ofNullable(null).orElse("Akash Gautam").toString();
        System.out.println(result);

        // ifPresent method
        optional.ifPresent(value -> System.out.println("Length: " + value.length()));
    }
}
