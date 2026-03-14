public class PatternPrinter {

    public static void main(String[] args) {

        printPattern();   // calling the function

    }

    // function to print pattern
    public static void printPattern() {

        int num = 1;

        for (int i = 1; i <= 5; i++) {        // rows
            for (int j = 1; j <= i; j++) {    // columns
                System.out.print(num + " ");
                num++;
            }
            System.out.println();
        }

    }
}
