import java.util.*;

class FourthClass {
    public static void main(String[] args) {
        // PATTERNS
        // HOLLOW RECTANGLE

        Scanner sc = new Scanner(System.in);
        System.out.println("enter number of rows:");
        int rows = sc.nextInt();

        Scanner sc2 = new Scanner(System.in);
        System.out.println("enter number of columns:");
        int cols = sc2.nextInt();

        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= cols; j++) {
                if (i == 1 || j == 1 || i == rows || j == cols) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println("");

        }

        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j--) {
                System.out.print("*");
            }
            System.out.println("");
        }

        for (int i = 1; i <= rows; i++) {
            for (int j = cols; j <= 1; j--) {
                System.out.print("*");
            }
            System.out.println(" ");
        }

    }
}