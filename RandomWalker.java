public class RandomWalker {
    // This program simulates a pedestrian randomly walking one step at a time.
    public static void main(String[] args) {
        int x = 0;
        int y = 0;
        System.out.println("(0, 0)");
        for (int i = 0; i < Integer.parseInt(args[0]); i++) {
            double random = Math.random();
            if (random < 0.25) {
                x = x + 1;
            }
            else {
                if (random < 0.5) {
                    x = x - 1;
                }
                else {
                    if (random < 0.75) {
                        y = y + 1;
                    }
                    else y = y - 1;
                }
            }
            System.out.println("(" + x + ", " + y + ")");
        }
        System.out.println("squared distance = " + (int) (Math.pow(x, 2) +
                Math.pow(y, 2)));
    }

}

