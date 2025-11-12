import java.util.Scanner;
public class hollowRectanglePattern {
    public static void hollow_rectangle() {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Rows number:");
        int R=sc.nextInt();
        System.out.print("Enter Columns number:");
        int C=sc.nextInt();
             //outer loop
        for (int  i=1; i<=R;i++ ){
            //inner-columns
            for(int j=1;j<=C;j++){
                //cell-(i,j)
                if(i==1||i==R||j==1||j==C){
                    //Boundary Ccell condition
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        hollow_rectangle();
    }
    
}
