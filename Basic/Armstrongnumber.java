import java.util.Scanner;

public class Armstrongnumber {
    public static void main(String[] args) {
            Scanner sc =new Scanner(System.in);

            int n=sc.nextInt();
            int count=0;
            int nn=n;
            while(nn!=0){     
                    n /= 10;
                    count++;
                }
            nn=n;
            int sum=0;
            while(nn>0){
                int lastDigit=nn%10;
                sum=sum +(int) Math.pow(lastDigit, count);

                nn=nn/10;
            }
        if(sum==n)System.out.println("Armstrong ..");
        else System.out.println("Not as Armstrong..");
        
        sc.close();
    }
}
