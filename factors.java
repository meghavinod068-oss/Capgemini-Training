import java.util.Scanner;

public class factors {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number to find its prime factors: ");
        int N = sc.nextInt();

        int number = N;

        System.out.print("Prime factors of " + N + " are: ");

        // Print the number of 2s that divide N
        while (number % 2 == 0) {
            System.out.print(2 + " ");
            number /= 2;
        }

        // Now number must be odd, so we can skip even numbers
        for (int i = 3; i * i <= number; i += 2) {
            while (number % i == 0) {
                System.out.print(i + " ");
                number /= i;
            }
        }

        // If number is still > 2, it is a prime factor
        if (number > 2) {
            System.out.print(number);
        }

        System.out.println(); // Just to move to next line
    }
}
