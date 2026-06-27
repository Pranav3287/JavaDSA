import java.util.Scanner;

public class Invertedhalfprymidno {
                public static void main(String[] args) {
                Scanner sc =new Scanner(System.in);
                int n=sc.nextInt();
                //row
                for(int i=1;i<=n;i++){
                    //col                       //row 1 12345
                    for(int j=1;j<=(n-i+1);j++){//row 2 1234   5-2+1 = 4 print(1234)
                        System.out.print(j);
                    }
                    System.out.println(" ");
                }

        }
}
