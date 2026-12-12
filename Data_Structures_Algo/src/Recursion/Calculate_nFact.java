package Recursion;

import java.util.Scanner;

public class Calculate_nFact {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the number from 1 to 100");
        int n = input.nextInt();
        
        int result = factorial(n);
        System.out.println(n + "! = " + result);
    }
    
    public static int factorial(int n) {
        if (n == 0) {
            return 1;
        } else {
            return n * factorial(n - 1);
        }
    }
}
