import java.util.Scanner;

public class Halfpyrmidnumber {
            public static void main(String[] args) {
            Scanner sc= new Scanner(System.in);
            int n=sc.nextInt();
            //row
            for(int i=1;i<=n;i++){
                //col
                for(int j=1;j<=i;j++){
                    //number5
                    System.out.print(j);
                }
                System.out.println();
            }

            sc.next();
        }
}
