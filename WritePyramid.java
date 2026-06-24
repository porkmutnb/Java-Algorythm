public class WritePyramid {
    public static void main(String[] args) {
        int levels = args.length > 0 ? Integer.parseInt(args[0]) : generateRandomLevels();
        printPyramid(levels);
        System.out.println();
        printInvertedPyramid(levels);
    }

    private static int generateRandomLevels() {
        return (int) (Math.random() * 10) + 3; // Random levels between 3 and 12
    }

    private static void printPyramid(int levels) {
        for (int i = 1; i <= levels; i++) {
            for (int j = 0; j < levels - i; j++) {
                System.out.print(" ");
            }
            for (int k = 0; k < 2 * i - 1; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    private static void printInvertedPyramid(int levels) {
        for (int i = levels; i >= 1; i--) {
            for (int j = 0; j < levels - i; j++) {
                System.out.print(" ");
            }
            for (int k = 0; k < 2 * i - 1; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
