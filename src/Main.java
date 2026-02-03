

public class Main {
    public static void main(String[] args) {
        Calculator calc = Calculator.instance.get();

        int a = calc.plus.apply(1, 2);
        calc.println.accept(a);
        int b = calc.minus.apply(1,1);
        calc.println.accept(b);
//        не сработает потому что на ноль делить нельзя, нужно в .devide
//        добавить проверку самую простую с блоком иф элс, можно придумать с трай
//        катч либо модернеизровать сам .devide


        int c = calc.devide.apply(a, b);
        int cc = calc.devideUltra.apply(a,b);

        calc.println.accept(c);
        calc.println.accept(cc);
    }

}

