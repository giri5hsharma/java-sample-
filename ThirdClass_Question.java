import java.util.*;

class ThirdClassQuestion {
    public static void main(String args[]) {
        // PRINT SUM OF FIRST N NATURAL NUMBERS
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;

        for (int i = 1; i <= n; i++) {
            sum += i;
        }

        System.out.printf("the sum of %d integers is: %d\n", n, sum);

        // PRINT TABLE OF NUMBER

        Scanner sc1 = new Scanner(System.in);
        int num = sc1.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.printf("%d * %d = %d\n", num, i, num * i);
            // System.out.println(num * i);
        }

    }
}