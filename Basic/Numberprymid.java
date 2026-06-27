import java.util.Scanner;

public class Numberprymid {
       public static void main(String[] args) {
                Scanner sc =new Scanner(System.in);
                int n= sc.nextInt();
                //row
                for (int i = 0; i <=n; i++) {
                    //col
                    //spaces
                    for(int j=1;j<=n-i;j++){
                        System.out.print(" ");
                    }

                    //number
                    for(int j=1;j<=i;j++){
                        System.out.print(i+" ");
                    }
                    System.out.println();
                }
        }
}
