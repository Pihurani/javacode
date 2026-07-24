import java.util.Scanner;

public class Take_input {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int a = sc.nextInt();

        System.out.println("The value of a is: " + a);

        sc.close();
    }
}