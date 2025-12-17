import java.util.*; //library for taking input

class FirstClass {
    public static void main(String args[]) {
        // output
        System.out.println("Hello World");
        System.out.println("guhdamn");
        System.out.println("guhdamn");
        System.out.println("*\n* *\n* * *");

        // variable and definiton

        // String nambee="giris shamra";
        double amn = 129302;
        int a = 10;
        int b = 5;
        System.out.println(a + b);
        System.out.println(amn);
        System.out.println((a * b) / (a - b));

        // figuring out the input shit

        // sc.next only for one token
        // sc.nextLine for entire line
        // sc.nextInt for integer vlaue

        Scanner sc = new Scanner(System.in); // this just defines the input class or object type shit
        String name = sc.next(); // this actually prmpts the input
        System.out.println(name);

        Scanner sc2 = new Scanner(System.in);
        String name2 = sc2.nextLine();
        System.out.println(name2);

        Scanner damn = new Scanner(System.in);

        // input and sum

        Scanner sc3 = new Scanner(System.in);
        int A = sc3.nextInt();

        Scanner sc4 = new Scanner(System.in);
        int B = sc4.nextInt();

        System.out.println(A + B);

    }
}