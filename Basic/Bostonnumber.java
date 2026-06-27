
import java.util.Scanner;

public class Bostonnumber {

    int sumofdigit(int n) {
        int sum = 0;
        while (n > 0) {
            int ld = n % 10;
            sum = sum + ld;
            n = n / 10;
        }
        return sum;
    }

    int primefactor(int n) {
        int sum = 0;
        int div = 2;
        while (n != 1) {
            if (n % div == 0) {
                n = n / div;
                sum = sum + sumofdigit(div);
            } else {
                div++;
            }

        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bostonnumber b = new Bostonnumber();
        int c=b.sumofdigit(23);
        int d=b.primefactor(34);

        if(c==d)System.out.println("Boeton number");
        else System.out.println("not a boeton number");
    }
}
