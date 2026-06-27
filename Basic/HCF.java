import java.util.Scanner;

public class HCF {
    	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        int hcf=0;
        for(int i=1;i<=n;i++){
            if(n % i==0 && m % i==0){
                hcf=i;
            }else{

            }
        }
        int lcm=0;
        for(int i=n;i<=1000;i++){
            if(i%n ==0 && i%m==0){
                lcm =i;
                break;
            }
        }
        System.out.println(lcm);


        int nlcm=(n*m)/hcf;
        System.out.println(nlcm);
        sc.close();
	}
}
