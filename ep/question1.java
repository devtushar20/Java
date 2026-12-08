import java.util.Scanner;

public class question1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (number % 2 == 0) {
            System.out.println("Square = " + (number * number));
        } else {
            System.out.println("The number is odd, so its square is not calculated.");
        }
        sc.close();
    }
}
