//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Calculator {
    public int add(int a, int b) {
        return a+b;
    }

    public int sub(int a, int b) {
        return a-b;
    }

    public int multiply(int a, int b) {
        return a*b;
    }

    public int div(int a, int b) {
        return a/b;
    }

    public static void main(String[] args) {
        Calculator cal = new Calculator();

        System.out.println(cal.add(2,5));
        System.out.println(cal.sub(3,2));
        System.out.println(cal.multiply(2,3));
        System.out.println(cal.div(10, 5));
        System.out.println("Made changes!");
    }
}