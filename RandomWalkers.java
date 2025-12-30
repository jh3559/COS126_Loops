public class RandomWalkers {
    // This program calculates the mean squared distance after a number of
    // trials (each with n steps taken).
    public static void main(String[] args) {
        int trial = Integer.parseInt(args[1]);
        int step = Integer.parseInt(args[0]);
        double sqdis = 0;
        for (int a = 0; a < trial; a++) {
            int x = 0;
            int y = 0;
            for (int i = 0; i < step; i++) {
                double random = Math.random();
                if (random < 0.25) {
                    x = x + 1;
                }
                else {
                    if (random < 0.50) {
                        x = x - 1;
                    }
                    else {
                        if (random < 0.75) {
                            y = y + 1;
                        }
                        else y = y - 1;
                    }
                }
            }
            sqdis = sqdis + (Math.pow(x, 2) + Math.pow(y, 2));

        }
        System.out.println("mean squared distance = " + sqdis / trial);
    }

}

