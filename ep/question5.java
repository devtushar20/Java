import java.util.Scanner;

public class question5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter age: ");
        int age = sc.nextInt();

        System.out.print("Enter gender (M/F): ");
        char gender = sc.next().toUpperCase().charAt(0);

        if (age < 0) {
            System.out.println("Invalid age.");
        } else if (age < 60) {
            System.out.println("Rate of interest: 5%");
        } else if (gender == 'M') {
            System.out.println("Rate of interest: 9%");
        } else if (gender == 'F') {
            System.out.println("Rate of interest: 9.5%");
        } else {
            System.out.println("Invalid gender.");
        }

        sc.close();
    }
}
