public class EvenOddChecker {
    public static void main(String[] args) {
        int number = 27;
        boolean isEven = number % 2 == 0;
        String result = isEven ? "Even" : "Odd";

        System.out.printf("%d is %s.%n", number, result);
    }
}