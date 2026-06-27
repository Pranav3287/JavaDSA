import java.util.Scanner;

public class Pirmefactor {
        public static void main(String[] args) {
            Scanner sc= new Scanner(System.in);
            int n=sc.nextInt();
            int div=2;
            while(n!=1){
                if(n%div == 0){
                    System.out.println(div+" ");
                    n=n/div;
                }
                else{
                    div++;
                }
            }
            System.out.println();
            sc.next();
        }
}
