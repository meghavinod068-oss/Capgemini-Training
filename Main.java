import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of flips: ");
        int n = sc.nextInt();

        // Check if positive
        if(n <= 0) {
            System.out.println("Please enter a positive integer.");
            return;
        }

        int heads = 0;
        int tails = 0;

        // Flip coin n times
        for(int i = 0; i < n; i++) {
            double random = Math.random(); // value between 0 and 1

            if(random < 0.5) {
                tails++;
            } else {
                heads++;
            }
        }

        // Calculate percentages
        double headsPercent = (heads * 100.0) / n;
        double tailsPercent = (tails * 100.0) / n;

        // Output results
        System.out.println("Heads Percentage: " + headsPercent + "%");
        System.out.println("Tails Percentage: " + tailsPercent + "%");
    }
}
