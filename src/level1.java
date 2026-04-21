import java.util.Scanner;

public class level1 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== LEVEL 1 MENU =====");
            System.out.println("1. Simple Interest");
            System.out.println("2. Handshakes");
            System.out.println("3. Triangle Run Rounds");
            System.out.println("4. Positive/Negative/Zero");
            System.out.println("5. Spring Season");
            System.out.println("6. Sum of Natural Numbers");
            System.out.println("7. Smallest & Largest (3 numbers)");
            System.out.println("8. Quotient & Remainder");
            System.out.println("9. Chocolates Distribution");
            System.out.println("10. Wind Chill");
            System.out.println("11. Trigonometric Functions");
            System.out.println("0. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1: simpleInterest(); break;
                case 2: handshakes(); break;
                case 3: triangleRun(); break;
                case 4: checkNumber(); break;
                case 5: springSeason(); break;
                case 6: sumNatural(); break;
                case 7: smallestLargest(); break;
                case 8: quotientRemainder(); break;
                case 9: chocolates(); break;
                case 10: windChill(); break;
                case 11: trigonometric(); break;
                case 0: return;
                default: System.out.println("Invalid choice");
            }
        }
    }

    // 1. Simple Interest
    public static void simpleInterest() {
        double p = sc.nextDouble();
        double r = sc.nextDouble();
        double t = sc.nextDouble();

        double si = calculateSI(p, r, t);

        System.out.println("Simple Interest = " + si);
    }

    public static double calculateSI(double p, double r, double t) {
        return (p * r * t) / 100;
    }

    // 2. Handshakes
    public static void handshakes() {
        int n = sc.nextInt();
        System.out.println("Handshakes = " + handshakeFormula(n));
    }

    public static int handshakeFormula(int n) {
        return (n * (n - 1)) / 2;
    }

    // 3. Triangle Run
    public static void triangleRun() {
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        double rounds = calculateRounds(a, b, c);
        System.out.println("Rounds needed = " + rounds);
    }

    public static double calculateRounds(double a, double b, double c) {
        double perimeter = a + b + c;
        return 5000 / perimeter;
    }

    // 4. Positive / Negative / Zero
    public static void checkNumber() {
        int n = sc.nextInt();
        int result = check(n);

        if (result == 1)
            System.out.println("Positive");
        else if (result == -1)
            System.out.println("Negative");
        else
            System.out.println("Zero");
    }

    public static int check(int n) {
        if (n > 0) return 1;
        if (n < 0) return -1;
        return 0;
    }

    // 5. Spring Season
    public static void springSeason() {
        int month = sc.nextInt();
        int day = sc.nextInt();

        if (isSpring(month, day))
            System.out.println("Its a Spring Season");
        else
            System.out.println("Not a Spring Season");
    }

    public static boolean isSpring(int m, int d) {
        return (m == 3 && d >= 20) || (m == 4 || m == 5) || (m == 6 && d <= 20);
    }

    // 6. Sum of natural numbers
    public static void sumNatural() {
        int n = sc.nextInt();
        System.out.println("Sum = " + sum(n));
    }

    public static int sum(int n) {
        int total = 0;
        for (int i = 1; i <= n; i++)
            total += i;
        return total;
    }

    // 7. Smallest & Largest
    public static void smallestLargest() {
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int[] result = findSmallestAndLargest(a, b, c);

        System.out.println("Smallest = " + result[0]);
        System.out.println("Largest = " + result[1]);
    }

    public static int[] findSmallestAndLargest(int a, int b, int c) {
        int min = Math.min(a, Math.min(b, c));
        int max = Math.max(a, Math.max(b, c));
        return new int[]{min, max};
    }

    // 8. Quotient & Remainder
    public static void quotientRemainder() {
        int num = sc.nextInt();
        int div = sc.nextInt();

        int[] result = findRemainderAndQuotient(num, div);

        System.out.println("Quotient = " + result[0]);
        System.out.println("Remainder = " + result[1]);
    }

    public static int[] findRemainderAndQuotient(int n, int d) {
        return new int[]{n / d, n % d};
    }

    // 9. Chocolates Distribution
    public static void chocolates() {
        int chocolates = sc.nextInt();
        int children = sc.nextInt();

        int[] result = findRemainderAndQuotient(chocolates, children);

        System.out.println("Each child gets = " + result[0]);
        System.out.println("Remaining = " + result[1]);
    }

    // 10. Wind Chill
    public static void windChill() {
        double t = sc.nextDouble();
        double v = sc.nextDouble();

        System.out.println("Wind Chill = " + calculateWindChill(t, v));
    }

    public static double calculateWindChill(double t, double v) {
        return 35.74 + 0.6215 * t + (0.4275 * t - 35.75) * Math.pow(v, 0.16);
    }

    // 11. Trigonometric Functions
    public static void trigonometric() {
        double angle = sc.nextDouble();

        double[] result = calculateTrig(angle);

        System.out.println("Sin = " + result[0]);
        System.out.println("Cos = " + result[1]);
        System.out.println("Tan = " + result[2]);
    }

    public static double[] calculateTrig(double angle) {
        double rad = Math.toRadians(angle);
        return new double[]{
            Math.sin(rad),
            Math.cos(rad),
            Math.tan(rad)
        };
    }
}