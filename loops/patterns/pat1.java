package loops.patterns;

public class pat1 {
    public static void main (String args[]){
        //Nested for loop
        int count = 0;
        for(int i = 1;i<=5; i++)
        {
            for(int j = 1;j<=5; j++)
            {
                ++count;
                System.out.printf("%02d ",count);
            }
            System.out.println("");
        }
    }
}
