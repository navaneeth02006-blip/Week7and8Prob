import java.util.*;

public class level3 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== LEVEL 3 MENU =====");
            System.out.println("1. Football Heights");
            System.out.println("2. Number Checker (Advanced)");
            System.out.println("3. Factors Advanced");
            System.out.println("4. OTP Generator");
            System.out.println("5. Calendar");
            System.out.println("6. Collinear Points");
            System.out.println("7. Employee Bonus (Random)");
            System.out.println("8. Distance & Line Equation");
            System.out.println("9. Student Scorecard");
            System.out.println("10. Matrix Operations");
            System.out.println("0. Exit");

            int ch = sc.nextInt();

            switch (ch) {
                case 1: footballHeights(); break;
                case 2: numberChecker(); break;
                case 3: factorsAdvanced(); break;
                case 4: otpProgram(); break;
                case 5: calendarProgram(); break;
                case 6: collinear(); break;
                case 7: employeeBonus(); break;
                case 8: distanceLine(); break;
                case 9: scorecard(); break;
                case 10: matrixOps(); break;
                case 0: return;
            }
        }
    }

    // 1. Football Heights
    static void footballHeights() {
        int[] h = new int[11];
        for (int i = 0; i < 11; i++)
            h[i] = (int)(Math.random() * 101) + 150;

        System.out.println("Heights: " + Arrays.toString(h));
        System.out.println("Shortest: " + min(h));
        System.out.println("Tallest: " + max(h));
        System.out.println("Mean: " + (sum(h) / (double)h.length));
    }

    static int sum(int[] arr) { int s=0; for(int x:arr)s+=x; return s;}
    static int min(int[] arr) { int m=arr[0]; for(int x:arr)m=Math.min(m,x); return m;}
    static int max(int[] arr) { int m=arr[0]; for(int x:arr)m=Math.max(m,x); return m;}

    // 2. Number Checker (combined)
    static void numberChecker() {
        int n = sc.nextInt();
        int[] d = digits(n);

        System.out.println("Digits: " + Arrays.toString(d));
        System.out.println("Armstrong: " + isArmstrong(n, d));
        System.out.println("Duck: " + isDuck(d));
        System.out.println("Palindrome: " + Arrays.equals(d, reverse(d)));
    }

    static int[] digits(int n) {
        int c = (""+n).length();
        int[] d = new int[c];
        for (int i = 0; i < c; i++) {
            d[i] = n % 10;
            n /= 10;
        }
        return d;
    }

    static boolean isDuck(int[] d) {
        for (int x : d) if (x == 0) return true;
        return false;
    }

    static boolean isArmstrong(int n, int[] d) {
        int sum = 0;
        for (int x : d) sum += Math.pow(x, d.length);
        return sum == n;
    }

    static int[] reverse(int[] arr) {
        int[] r = new int[arr.length];
        for (int i = 0; i < arr.length; i++)
            r[i] = arr[arr.length - 1 - i];
        return r;
    }

    // 3. Factors Advanced
    static void factorsAdvanced() {
        int n = sc.nextInt();
        List<Integer> f = new ArrayList<>();

        for (int i = 1; i <= n; i++)
            if (n % i == 0) f.add(i);

        System.out.println("Factors: " + f);

        int sum = 0, prod = 1;
        double cubeProd = 1;

        for (int x : f) {
            sum += x;
            prod *= x;
            cubeProd *= Math.pow(x, 3);
        }

        System.out.println("Sum: " + sum);
        System.out.println("Product: " + prod);
        System.out.println("Product of cubes: " + cubeProd);
    }

    // 4. OTP
    static void otpProgram() {
        int[] otp = new int[10];

        for (int i = 0; i < 10; i++)
            otp[i] = (int)(Math.random() * 900000) + 100000;

        System.out.println(Arrays.toString(otp));
    }

    // 5. Calendar (simplified)
    static void calendarProgram() {
        int month = sc.nextInt();
        int year = sc.nextInt();

        System.out.println("Calendar logic (simplified)");
        System.out.println("Month: " + month + " Year: " + year);
    }

    // 6. Collinear
    static void collinear() {
        int x1=2,y1=4,x2=4,y2=6,x3=6,y3=8;

        int area = x1*(y2-y3)+x2*(y3-y1)+x3*(y1-y2);

        System.out.println(area==0 ? "Collinear" : "Not Collinear");
    }

    // 7. Employee Bonus (Random)
    static void employeeBonus() {
        double totalBonus=0;

        for(int i=0;i<10;i++){
            double salary=(int)(Math.random()*90000)+10000;
            int years=(int)(Math.random()*10);

            double bonus=(years>5)?salary*0.05:salary*0.02;
            totalBonus+=bonus;
        }

        System.out.println("Total Bonus: "+totalBonus);
    }

    // 8. Distance & Line
    static void distanceLine() {
        double x1=1,y1=2,x2=3,y2=4;

        double dist=Math.sqrt(Math.pow(x2-x1,2)+Math.pow(y2-y1,2));
        double m=(y2-y1)/(x2-x1);
        double b=y1-m*x1;

        System.out.println("Distance: "+dist);
        System.out.println("Line: y="+m+"x+"+b);
    }

    // 9. Scorecard
    static void scorecard() {
        int n=5;
        int[][] marks=new int[n][3];

        for(int i=0;i<n;i++)
            for(int j=0;j<3;j++)
                marks[i][j]=(int)(Math.random()*100);

        for(int i=0;i<n;i++){
            int total=marks[i][0]+marks[i][1]+marks[i][2];
            double avg=total/3.0;
            System.out.println(total+"\t"+avg);
        }
    }

    // 10. Matrix Ops
    static void matrixOps() {
        int[][] a={{1,2},{3,4}};
        int[][] b={{5,6},{7,8}};

        System.out.println("Addition:");
        for(int i=0;i<2;i++){
            for(int j=0;j<2;j++)
                System.out.print(a[i][j]+b[i][j]+" ");
            System.out.println();
        }
    }
}