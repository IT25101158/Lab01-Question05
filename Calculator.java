public class Calculator {

    // --- Calculator methods ---
    int add(int a, int b) {
        return a + b;
    }

    int multiply(int a, int b) {
        return a * b;
    }

    int square(int x) {
        return x * x;
    }

    // --- Main method to test the expressions ---
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        // Expression 1: (3*4 + 5*7)^2
        int part1 = calc.multiply(3, 4);     // 12
        int part2 = calc.multiply(5, 7);     // 35
        int sum1  = calc.add(part1, part2);  // 47
        int expr1 = calc.square(sum1);       // 47^2

        // Expression 2: (4 + 7)^2 + (8 + 3)^2
        int sumA  = calc.add(4, 7);          // 11
        int sumB  = calc.add(8, 3);          // 11
        int sqA   = calc.square(sumA);       // 121
        int sqB   = calc.square(sumB);       // 121
        int expr2 = calc.add(sqA, sqB);      // 242

        // Display results
        System.out.println("Result of (3*4 + 5*7)^2  = " + expr1);
        System.out.println("Result of (4 + 7)^2 + (8 + 3)^2 = " + expr2);
    }
}