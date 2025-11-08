//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        try {
            Calculator calc = Calculator.instance.get();
            int a = calc.plus.apply(1, 2);
            int b = calc.minus.apply(1,1);
            //ошибка здесь - деление на ноль. Чтобы не было ошибки, надо сделать try-catch
            int c = calc.devide.apply(a, b);
            calc.println.accept(c);
        }
        catch (ArithmeticException e) {
            System.out.println("Ошибка: деление на ноль");
        }
    }

}