import java.util.Scanner;

public class Main {


    public static void aaaa(int n) {
        if (n == 0) return;
        aaaa(n / 10);
        System.out.println(n % 10);
    }


    public static int sum(int[] arr, int i) {
        if (i == arr.length) return 0;
        return arr[i] + sum(arr, i + 1);
    }


    public static boolean tPrime(int n, int i) {
        if (n <= 2) return n == 2;
        if (n % i == 0) return false;
        if (i * i > n) return true;
        return tPrime(n, i + 1);
    }


    public static int factorial(int n) {
        if (n == 0) return 1;
        return n * factorial(n - 1);
    }


    public static int fibonacci(int n) {
        if (n <= 1) return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }


    public static int power(int a, int n) {
        if (n == 0) return 1;
        return a * power(a, n - 1);
    }


    public static void reverse(int[] arr, int i) {
        if (i == arr.length) return;
        reverse(arr, i + 1);
        System.out.print(arr[i] + " ");
    }


    public static boolean Digit(String s, int i) {
        if (i == s.length()) return true;
        if (!Character.isDigit(s.charAt(i))) return false;
        return Digit(s, i + 1);
    }


    public static int Chars(String s) {
        if (s.isEmpty()) return 0;
        return 1 + Chars(s.substring(1));
    }


    public static int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.println("Task 1:");
        aaaa(5481);


        System.out.println(" ");
        int[] arr = {3, 2, 4, 1};
        int sum = sum(arr, 0);
        System.out.println((double) sum / arr.length);


        System.out.println("  ");
        System.out.println(tPrime(7, 2) ? "Prime" : "Composite");


        System.out.println("  ");
        System.out.println(factorial(5));


        System.out.println("  ");
        System.out.println(fibonacci(5));


        System.out.println("  ");
        System.out.println(power(2, 10));


        System.out.println("  ");
        int[] arr2 = {1, 4, 6, 2};
        reverse(arr2, 0);
        System.out.println();


        System.out.println("  ");
        System.out.println(Digit("123456", 0) ? "Yes" : "No");


        System.out.println("  ");
        System.out.println(Chars("hello"));


        System.out.println("  ");
        System.out.println(gcd(32, 48));
    }
}