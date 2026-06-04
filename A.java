import java.util.*;

public class A {
public static void main(String args[]){
    System.out.println("it works");
    System.out.println("this is test3");

    int arr[] = new int[10];
    for(int i=1;i<=10;i++){  // off-by-one: causes ArrayIndexOutOfBoundsException
        arr[i]=1;
    }

    String s = null;
    System.out.println(s.length());  // NullPointerException

    int result = divide(5, 0);  // ArithmeticException: / by zero
    System.out.println(result);
}

public static int divide(int a, int b) {
    return a / b;
}

public static String shout(String s) {
    return s.toUperCase();  // typo: toUperCase instead of toUpperCase
}

}
