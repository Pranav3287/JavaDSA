import java.util.Scanner;

public class Rightprymid {
            public static void main(String[] args) {
                Scanner sc =new Scanner(System.in);

                int n=sc.nextInt();
                //row
                for(int i=1;i<=n;i++){
                    //col space
                    for(int j=1;j<=n-i;j++){
                        System.out.print(" ");
                    }
                    //star
                    for(int star=1;star<=i;star++){
                        System.out.print("*");
                    }
                    System.out.println();
                }
            }
}
