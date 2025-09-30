import java.util.function.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        /// Томонку функционалдык интерфейстерди карап алардын методдоруна бирден мисал жазгыла

        /// Consumer<String> consumer;
        Consumer<String> consumer = s -> System.out.println("Hello " + s);
        consumer.accept("Aibiyke");

        /// BiConsumer<String, Integer> biConsumer;
        BiConsumer<String, Integer> biConsumer = (name, age) ->
                System.out.println(name + " is " + age + " years old");
        biConsumer.accept("Kuba", 25);

        /// Supplier<String> supplier;
        Supplier<String> supplier = () -> "I supply this string";
        System.out.println(supplier.get());

        /// Predicate<String> predicate;
        Predicate<String> predicate = s -> s.length() > 5;
        System.out.println(predicate.test("Hello"));
        System.out.println(predicate.test("Hello world"));

        /// BiPredicate<String, Integer> biPredicate;
        BiPredicate<String, Integer> biPredicate = (name, age) -> age >= 18;
        System.out.println(biPredicate.test("Meerim", 20));
        System.out.println(biPredicate.test("Jibek", 15));

        /// Function<String, Integer> function;
        Function<String, Integer> function = s -> s.length();
        System.out.println(function.apply("Hello"));

        /// BiFunction<String, String, Integer> biFunction;
        BiFunction<String, String, Integer> biFunction = (a, b) -> a.length() + b.length();
        System.out.println(biFunction.apply("Hello", "World"));







    }
}