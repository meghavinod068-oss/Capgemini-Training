import java.util.Scanner;

public class HarmonicNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of N (N must be > 0): ");
        int N = sc.nextInt();

        // Validate input
        if (N <= 0) {
            System.out.println("Invalid input! N must be greater than 0.");
            return;
        }

        double harmonic = 0.0;

        // Calculate harmonic series: 1/1 + 1/2 + ... + 1/N
        for (int i = 1; i <= N; i++) {
            harmonic += 1.0 / i;
        }

        System.out.println("The " + N + "th Harmonic Value is: " + harmonic);
    }
}
