import java.util.*;

public class A {
public static void main(String args[]){
    System.out.println("it works");
    System.out.println("this is test3");

    // Error 1: infinite loop - condition never becomes false
    int count = 10;
    while (count > 0) {
        System.out.println(count);
        count++;  // should be count--
    }

    // Error 2: wrong type comparison
    String name = "hello";
    if (name == "hello") {  // should use .equals()
        System.out.println("matched");
    }

    // Error 3: integer overflow ignored
    int big = Integer.MAX_VALUE + 1;
    System.out.println(big);
}

// Error 4: missing return statement path
public static int absValue(int n) {
    if (n < 0) {
        return -n;
    }
    // missing return for n >= 0
}

// Error 5: wrong array initialization, unused import
public static void printSquares() {
    int[] squares = new int[-5];  // negative array size
    for (int i = 0; i < squares.length; i++) {
        squares[i] = i * i;
    }
}

}
