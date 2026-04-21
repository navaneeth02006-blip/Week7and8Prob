import java.util.Scanner;

public class level2 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== LEVEL 2 MENU =====");
            System.out.println("1. Factors + Sum + Product + Sum of Squares");
            System.out.println("2. Sum of N (Recursion vs Formula)");
            System.out.println("3. Leap Year");
            System.out.println("4. Unit Converter");
            System.out.println("5. Student Vote Checker");
            System.out.println("6. Youngest & Tallest Friends");
            System.out.println("7. Number Check + Compare");
            System.out.println("8. BMI (2D Array)");
            System.out.println("9. Quadratic Roots");
            System.out.println("10. Random Numbers Stats");
            System.out.println("0. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1: factorsProgram(); break;
                case 2: sumComparison(); break;
                case 3: leapYear(); break;
                case 4: unitConverterMenu(); break;
                case 5: studentVote(); break;
                case 6: friends(); break;
                case 7: numberCheck(); break;
                case 8: bmi2D(); break;
                case 9: quadratic(); break;
                case 10: randomStats(); break;
                case 0: return;
                default: System.out.println("Invalid choice");
            }
        }
    }

    // 1. Factors
    public static void factorsProgram() {
        int n = sc.nextInt();
        int[] factors = getFactors(n);

        System.out.println("Factors:");
        for (int f : factors) System.out.print(f + " ");

        System.out.println("\nSum = " + sum(factors));
        System.out.println("Product = " + product(factors));
        System.out.println("Sum of Squares = " + sumSquares(factors));
    }

    public static int[] getFactors(int n) {
        int count = 0;
        for (int i = 1; i <= n; i++)
            if (n % i == 0) count++;

        int[] arr = new int[count];
        int index = 0;

        for (int i = 1; i <= n; i++)
            if (n % i == 0) arr[index++] = i;

        return arr;
    }

    public static int sum(int[] arr) {
        int s = 0;
        for (int x : arr) s += x;
        return s;
    }

    public static int product(int[] arr) {
        int p = 1;
        for (int x : arr) p *= x;
        return p;
    }

    public static double sumSquares(int[] arr) {
        double s = 0;
        for (int x : arr) s += Math.pow(x, 2);
        return s;
    }

    // 2. Recursion vs Formula
    public static void sumComparison() {
        int n = sc.nextInt();
        int rec = sumRec(n);
        int formula = n * (n + 1) / 2;

        System.out.println("Recursion = " + rec);
        System.out.println("Formula = " + formula);
    }

    public static int sumRec(int n) {
        if (n == 1) return 1;
        return n + sumRec(n - 1);
    }

    // 3. Leap Year
    public static void leapYear() {
        int year = sc.nextInt();
        System.out.println(isLeap(year) ? "Leap Year" : "Not Leap Year");
    }

    public static boolean isLeap(int y) {
        return (y >= 1582) && ((y % 4 == 0 && y % 100 != 0) || (y % 400 == 0));
    }

    // 4. Unit Converter
    public static void unitConverterMenu() {
        double val = sc.nextDouble();
        System.out.println("Km->Miles: " + kmToMiles(val));
        System.out.println("Miles->Km: " + milesToKm(val));
        System.out.println("Meters->Feet: " + metersToFeet(val));
        System.out.println("Feet->Meters: " + feetToMeters(val));
        System.out.println("F->C: " + fToC(val));
        System.out.println("C->F: " + cToF(val));
    }

    public static double kmToMiles(double km) { return km * 0.621371; }
    public static double milesToKm(double m) { return m * 1.60934; }
    public static double metersToFeet(double m) { return m * 3.28084; }
    public static double feetToMeters(double f) { return f * 0.3048; }
    public static double fToC(double f) { return (f - 32) * 5 / 9; }
    public static double cToF(double c) { return (c * 9 / 5) + 32; }

    // 5. Student Vote
    public static void studentVote() {
        int[] ages = new int[10];

        for (int i = 0; i < 10; i++) {
            ages[i] = sc.nextInt();
            System.out.println(canVote(ages[i]));
        }
    }

    public static boolean canVote(int age) {
        if (age < 0) return false;
        return age >= 18;
    }

    // 6. Friends
    public static void friends() {
        int[] age = new int[3];
        double[] height = new double[3];
        String[] names = {"Amar", "Akbar", "Anthony"};

        for (int i = 0; i < 3; i++) {
            age[i] = sc.nextInt();
            height[i] = sc.nextDouble();
        }

        int y = youngest(age);
        int t = tallest(height);

        System.out.println("Youngest: " + names[y]);
        System.out.println("Tallest: " + names[t]);
    }

    public static int youngest(int[] age) {
        int min = 0;
        for (int i = 1; i < age.length; i++)
            if (age[i] < age[min]) min = i;
        return min;
    }

    public static int tallest(double[] h) {
        int max = 0;
        for (int i = 1; i < h.length; i++)
            if (h[i] > h[max]) max = i;
        return max;
    }

    // 7. Number Check
    public static void numberCheck() {
        int[] arr = new int[5];
        for (int i = 0; i < 5; i++) arr[i] = sc.nextInt();

        for (int n : arr) {
            if (isPositive(n)) {
                System.out.println(n + (isEven(n) ? " Even" : " Odd"));
            } else {
                System.out.println("Negative");
            }
        }

        int cmp = compare(arr[0], arr[4]);
        System.out.println(cmp == 0 ? "Equal" : (cmp == 1 ? "First greater" : "Last greater"));
    }

    public static boolean isPositive(int n) { return n >= 0; }
    public static boolean isEven(int n) { return n % 2 == 0; }
    public static int compare(int a, int b) {
        if (a > b) return 1;
        if (a < b) return -1;
        return 0;
    }

    // 8. BMI
    public static void bmi2D() {
        double[][] data = new double[10][3];
        String[] status = new String[10];

        for (int i = 0; i < 10; i++) {
            data[i][0] = sc.nextDouble();
            data[i][1] = sc.nextDouble() / 100;

            data[i][2] = data[i][0] / (data[i][1] * data[i][1]);

            if (data[i][2] < 18.5) status[i] = "Underweight";
            else if (data[i][2] < 25) status[i] = "Normal";
            else status[i] = "Overweight";
        }

        for (int i = 0; i < 10; i++)
            System.out.println(data[i][2] + " " + status[i]);
    }

    // 9. Quadratic
    public static void quadratic() {
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        double d = b * b - 4 * a * c;

        if (d > 0) {
            double r1 = (-b + Math.sqrt(d)) / (2 * a);
            double r2 = (-b - Math.sqrt(d)) / (2 * a);
            System.out.println(r1 + " " + r2);
        } else if (d == 0) {
            System.out.println(-b / (2 * a));
        } else {
            System.out.println("No real roots");
        }
    }

    // 10. Random Stats
    public static void randomStats() {
        int[] arr = generateRandom(5);
        double[] res = stats(arr);

        System.out.println("Avg = " + res[0]);
        System.out.println("Min = " + res[1]);
        System.out.println("Max = " + res[2]);
    }

    public static int[] generateRandom(int size) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++)
            arr[i] = (int)(Math.random() * 9000) + 1000;
        return arr;
    }

    public static double[] stats(int[] arr) {
        int min = arr[0], max = arr[0];
        double sum = 0;

        for (int x : arr) {
            sum += x;
            min = Math.min(min, x);
            max = Math.max(max, x);
        }

        return new double[]{sum / arr.length, min, max};
    }
}