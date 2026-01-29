package Question5;

import java.util.function.Supplier;

public class SupplierFunctionalInterface {
    public static void main(String[] args) {

        Supplier<String> supplier = () -> "Faiz Ahmad";
        System.out.println(supplier.get());
    }
}
