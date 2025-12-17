import java.util.*;

class thirdClass {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("please enter first number");
        int n1 = sc.nextInt();

        Scanner sc2 = new Scanner(System.in);
        System.out.println("please enter second number");
        int n2 = sc2.nextInt();

        System.out.println("enter operation u want to perform based on numbers (1-4)");
        Scanner sc3 = new Scanner(System.in);
        int n3 = sc3.nextInt();

        switch (n3) {
            case 1:
                System.out.println("you chose addition");
                System.out.println(n1 + n2);
                break;
            case 2:
                System.out.println("you chose subtract");
                System.out.println(n1 - n2);
                break;
            case 3:
                System.out.println("you chose multiply");
                System.out.println(n1 * n2);
                break;
            case 4:
                System.out.println("you chose divide");
                System.out.println(n1 / n2);
                break;
            default:
                System.out.println("choose valid numebr between 1-4!");
        }
    }
}