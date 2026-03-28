package org.example;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     System.out.println("1 problem:");
     int n1 =  sc.nextInt();
     int result_1 = sumOfTheSquares(n1);
     System.out.println("1 problem: " + result_1);

     System.out.println("2 problem: ");
     System.out.print("Enter size: ");
     int size = sc.nextInt();

     int[] arr = new int[size];
     System.out.print("Enter " + size + "values");
     for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
     }
     System.out.print("Enter n: ");

     int n2 = sc.nextInt();
     int result2 = sumArrayElements(arr, n2);
     System.out.println("2 problem: " + result2);


     System.out.println("3 problem: ");
     int n3 = sc.nextInt();
     int b = sc.nextInt();
     int result_3 = sumOfThePowers(b ,n3);
     System.out.println("3 problem: " + result_3);

     System.out.println("4 problem: ");
     int n4 = sc.nextInt();
     Reverse(sc,n4);
     System.out.println("4 problem: " + n4);


    }
    public static int sumOfTheSquares(int n) {
        // Validation, in case of mistake
        if (n <= 0) {
            return 0;
        }
        // Recursive formula as in task -> n^2 + sum of squares of (n-1)
        return (n * n) + sumOfTheSquares(n - 1);
        // O(n) depends on number of recursive function calls
    }

    public static int sumOfThePowers(int b, int n) {
        // Validation, in case of mistake
        if (n < 0) {
            return 0;
        }
        // Recursive formula -> b^n + sum of powers from 0 to (n-1)
        return (int) Math.pow(b, n) + sumOfThePowers(b, n - 1);
        // O(n) depends on number of recursive function calls
    }

    public static void Reverse(Scanner sc, int n) {
        // Validation, in case of mistake
        if (n == 0) {
            return;
        }

        int Current = sc.nextInt();
        // Recursively process remaining elements first
        Reverse(sc, n - 1);
        // Print current after recursion ,creates reverse order
        System.out.print(Current + " ");
        // O(n) depends on number of recursive function calls
    }

    public static int sumArrayElements(int[] arr, int n) {
        // Validation, in case of mistake
        if (n <= 0) {
            return 0;
        }
        // Recursive formula -> element at index (n-1) + sum of first (n-1) elements
        return arr[n - 1] + sumArrayElements(arr, n - 1);
        // O(n) depends on number of recursive function calls(n-1)
    }
}