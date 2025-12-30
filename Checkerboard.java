public class Checkerboard {
    // This program produces a nXn checkerboard.
    public static void main(String[] args) {
        int n = Integer.parseInt(args[0]);
        for (int a = 1; a < n + 1; a++) {
            if (a % 2 == 0) System.out.print(" ");
            for (int i = 0; i < (n - 1); i++) {
                System.out.print("* ");
            }
            if (a % 2 == 0) System.out.println("*");
            else System.out.println("* ");
        }
    }
}
