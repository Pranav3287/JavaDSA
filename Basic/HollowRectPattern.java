import java.util.Scanner;

public class HollowRectPattern {
            public static void main(String[] args) {
            Scanner sc= new Scanner(System.in);
            int n=sc.nextInt();
            //outer loop row
                for(int i=1;i<=n;i++){
                    //col
                    for(int j=1;j<=n;j++){
                        if(i==1 || j==1 || i==n || j==n){
                            System.out.print("*");
                        }else{
                            System.out.print(" ");
                        }
                    }
                    System.out.println();
                }
            sc.next();
        }
}
