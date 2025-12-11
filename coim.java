public class coim {

    public static void main(String[] args) {

        int n = 10;   // number of flips (you can change this)
        int heads = 0;
        int tails = 0;

        for (int i = 0; i < n; i++) {
            double random = Math.random();  // value between 0 and 1

            if (random < 0.5) {
                tails++;
            } else {
                heads++;
            }
        }

        double headsPercent = (heads * 100.0) / n;
        double tailsPercent = (tails * 100.0) / n;

        System.out.println("Total Flips: " + n);
        System.out.println("Heads Percentage: " + headsPercent + "%");
        System.out.println("Tails Percentage: " + tailsPercent + "%");
    }
}
