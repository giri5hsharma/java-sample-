import java.util.*;

class SecondClass {
    public static void main(String args[]) {
        Scanner age = new Scanner(System.in);
        int damn = age.nextInt();

        System.out.println(damn);

        if (damn > 10) {
            System.out.println("over 10");
        } else if (damn > 20) {
            System.out.println("over 20!");
        } else {
            System.out.println("u still a kid!");
        }

        // SWITCHES
        Scanner button = new Scanner(System.in);
        int option= button.nextInt();

        switch(option){
            case 1: System.out.println("hello");
            break;
            case 2: System.out.println("bonjour");
            break;
            case 3: System.out.println("guten tag!");
            break;
            default: System.out.println("invalid button");
        }
    }
}
