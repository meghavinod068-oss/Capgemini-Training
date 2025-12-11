import java.util.Scanner;

public class power {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of N (0 to 30): ");
        int N = sc.nextInt();

        // Check range condition
        if (N < 0 || N > 30) {
            System.out.println("Invalid input! N must be between 0 and 30.");
            return;
        }

        System.out.println("Powers of 2 up to 2^" + N + ":");

        int power = 1; // This is 2^0

        // Loop from 0 to N
        for (int i = 0; i <= N; i++) {
            System.out.println("2^" + i + " = " + power);
            power = power * 2; // Multiply by 2 to get the next power
        }
    }
}
