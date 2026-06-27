import java.util.Scanner;

public class Secondlargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int fl=0;
        int sl=0;
        int digit=0;
        while(n>0){
            digit =n % 10;
            if(digit>fl){
                sl=fl;
                fl=digit;
            }else if(digit>sl){
                sl=digit;
            }
            n /=10;
        }
        System.out.println(sl);
	}
}
