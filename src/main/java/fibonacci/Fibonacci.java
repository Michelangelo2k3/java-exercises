package fibonacci;

public class Fibonacci {

    public static void main(String[] args) {
        printFibonacci(50);
    }

    public static void printFibonacci(int count) {

        long first = 0;
        long second = 1;

        for (int i = 0; i < count; i++) {
            System.out.println(first);

            long sum = first + second;
            first = second;
            second = sum;
        }
    }
}
