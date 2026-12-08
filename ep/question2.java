import java.util.Scanner;

public class question2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (number > 0) {
            System.out.println("Cube = " + (number * number * number));
        } else if (number < 0) {
            System.out.println("Square = " + (number * number));
        } else {
            System.out.println("The number is zero.");
        }
        sc.close();
    }
}
