import java.util.Scanner;

public class question4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks of 5 subjects: ");
        int m1 = sc.nextInt();
        int m2 = sc.nextInt();
        int m3 = sc.nextInt();
        int m4 = sc.nextInt();
        int m5 = sc.nextInt();

        if (m1 < 0 || m1 > 100 || m2 < 0 || m2 > 100 ||
            m3 < 0 || m3 > 100 || m4 < 0 || m4 > 100 ||
            m5 < 0 || m5 > 100) {
            System.out.println("Please enter marks between 0 and 100.");
        } else {
            int total = m1 + m2 + m3 + m4 + m5;
            int average = total / 5;

            System.out.println("Total marks: " + total);
            System.out.println("Average: " + average);

            switch (average / 10) {
                case 10:
                case 9:
                    System.out.println("Grade: A");
                    break;
                case 8:
                    System.out.println("Grade: B");
                    break;
                case 7:
                    System.out.println("Grade: C");
                    break;
                case 6:
                    System.out.println("Grade: D");
                    break;
                case 5:
                    System.out.println("Grade: E");
                    break;
                default:
                    System.out.println("Grade: F");
            }
        }

        sc.close();
    }
}
