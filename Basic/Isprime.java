import java.util.*;
public class Isprime
{
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int number=sc.nextInt();
        
        for(int i=2;i<number-1;i++){
            if(!(number % i==0)){
                System.out.println("number is prime ...");
                break;
            }else{
                System.out.println("number is not a prime ...");
                break;
            }
        }
        sc.close();
	}
}