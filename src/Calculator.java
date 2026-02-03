import java.util.function.*;

public class Calculator {
    static Supplier<Calculator> instance = () -> new Calculator();

    BinaryOperator<Integer> plus = (x, y) -> x + y;
    BinaryOperator<Integer> minus = (x, y) -> x - y;
    BinaryOperator<Integer> multiply = (x, y) -> x * y;

    // вариант колхоз
    BinaryOperator<Integer> devide = (x, y) -> {
        if (y != 0) {
            int resalt = x / y;
            return resalt;
        } else System.out.println("на ноль делить нельзя!");
        return y;
    };
    //  вариант в одну строку, делал по аналогии abc
    BinaryOperator<Integer> devideUltra = (x, y) -> y != 0 ? x / y : 0;

    UnaryOperator<Integer> pow = x -> x * x;
    UnaryOperator<Integer> abs = x -> x > 0 ? x : x * -1;

    Predicate<Integer> isPositive = x -> x > 0;

    Consumer<Integer> println = System.out::println;

}
