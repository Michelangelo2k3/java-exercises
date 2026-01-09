package fizzbuzz;

public class FizzBuzz {

    public static void main(String[] args) {
        runFizzBuzz();
    }

    public static void runFizzBuzz() {

        for (int i = 1; i <= 100; i++) {

            boolean divisibleByThree = i % 3 == 0;
            boolean divisibleByFive = i % 5 == 0;

            if (divisibleByThree && divisibleByFive) {
                System.out.println("fizzbuzz");
            } else if (divisibleByThree) {
                System.out.println("fizz");
            } else if (divisibleByFive) {
                System.out.println("buzz");
            } else {
                System.out.println(i);
            }
        }
    }
}
