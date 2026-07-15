package loops.patterns;
import java.util.Scanner;
public class hollowRectangle {
    public static void main(String args[]){
        try (Scanner scan = new Scanner(System.in)) {
            int n ,m;
            System.out.printf("Enter the value of row: ");
            n = scan.nextInt();
            System.out.printf("Enter the value of column: ");
            m = scan.nextInt();
            //outer loop
            for(int i=1;i<=n;i++){
                //inner loop
                for(int j=1;j<=m;j++){ //conditions
                    if(i==1||j==1||i==n||j==m){
                        System.out.print("* ");
                    }
                    else{
                        System.out.print("  ");
                    }
                }
                System.out.println("");
            }
        }
    }
}