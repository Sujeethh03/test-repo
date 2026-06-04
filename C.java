public class C {

    // Error 1: class name doesn't match (should be C, not Calculator)
    public static void main(String[] args) {
        Calculator calc = new Calculator();  // Calculator class doesn't exist
        System.out.println(calc.add(2, 3));
    }

    // Error 2: method declared void but has a return statement
    public void doNothing() {
        return 42;
    }

    // Error 3: unreachable code
    public static int getZero() {
        return 0;
        System.out.println("done");  // unreachable
    }

    // Error 4: duplicate method signature
    public static int add(int a, int b) {
        return a + b;
    }

    public static int add(int a, int b) {
        return a - b;  // wrong logic too
    }

}
