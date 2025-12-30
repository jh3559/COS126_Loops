public class Ordered {
    // This program determines whether a list of numbers are ordered.
    public static void main(String[] args) {
        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);
        int c = Integer.parseInt(args[2]);
        boolean result = (a > b && b > c) || (c > b && b > a);
        System.out.println(result);
    }
}
