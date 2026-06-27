import java.util.Scanner;

public class Butterflypattern {
     public static void main(String[] args) {
                Scanner sc =new Scanner(System.in);
                int n=sc.nextInt();
                //upper butterfly
                //row
                for(int i=1;i<=n;i++){
                    //star
                    for(int j=1;j<=i;j++){
                        System.out.print("*");
                    }
                    //spaces
                    int space=2*(n-i);
                    for(int j=1;j<=space;j++){
                        System.out.print(" ");
                    }

                    //star
                    for(int j=1;j<=i;j++){
                        System.out.print("*");
                    }
                System.out.println();
                }
                
                //lower butterfly
                //row
                for(int i=n;i<=1;i--){
                    //star
                    for(int j=1;j<=i;j++){
                        System.out.print("*");
                    }
                    //spaces
                    int space=2*(n-i);
                    for(int j=1;j<=space;j++){
                        System.out.print(" ");
                    }

                    //star
                    for(int j=1;j<=i;j++){
                        System.out.print("*");
                    }
                System.out.println();
                }
        }
}
