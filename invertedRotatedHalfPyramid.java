import java.util.Scanner;
public class invertedRotatedHalfPyramid {
    public static void half(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int R = sc.nextInt();

        for (int i = 1; i <= R; i++) {
            for (int j = 1; j <= R - i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= i; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        half();
    }
}