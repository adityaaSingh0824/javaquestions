import java.util.Scanner;
public class invertedHalfPyramidWithNumber {
    public static void halfnumber(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            //inner loop for number  
            for (int j = 1; j <= n - i+1; j++) {
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        halfnumber();
    }
}