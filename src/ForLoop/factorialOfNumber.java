package ForLoop;

import java.util.Scanner;

public class factorialOfNumber {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Write th number: ");
        int n = sc.nextInt();
        long factorial = 1;
        for (int i = 2; i <= n; i++) {
            factorial = factorial * i;
        }
        System.out.println("Factorial is: " + factorial);
    }
}
