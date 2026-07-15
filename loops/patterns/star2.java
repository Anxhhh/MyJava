package loops.patterns;

public class star2 {
    public static void main(String args[]){
        //inverted star pattern
        for(int i=1;i<=5;i++){
            for(int j=1;j<=5-i+1;j++){
                System.out.printf("* ");
            }
            System.out.println("");
        }
    }
}
