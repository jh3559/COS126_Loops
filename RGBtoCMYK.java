public class RGBtoCMYK {
    // This program converts a color from the RGB format to the CMYK format.
    public static void main(String[] args) {
        int red = Integer.parseInt(args[0]);
        int green = Integer.parseInt(args[1]);
        int blue = Integer.parseInt(args[2]);
        double white = Math.max(Math.max(red / 255.0, green / 255.0), blue / 255.0);
        double cyan = (white - red / 255.0) / white;
        double magenta = (white - green / 255.0) / white;
        double yellow = (white - blue / 255.0) / white;
        System.out.println("red = " + red);
        System.out.println("green = " + green);
        System.out.println("blue = " + blue);
        if (white == 0.0) System.out.println("cyan = " + 0.0);
        else System.out.println("cyan = " + cyan);
        if (white == 0.0) System.out.println("magenta = " + 0.0);
        else System.out.println("magenta = " + magenta);
        if (white == 0.0) System.out.println("yellow = " + 0.0);
        else System.out.println("yellow = " + yellow);
        System.out.println("black = " + (1 - white));
    }
}
