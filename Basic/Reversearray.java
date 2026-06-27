
import java.util.Scanner;

public class Reversearray {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int arr[] = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        /*int nar[] = new int[arr.length];
        int x = 0;
        for (int i = arr.length - 1; i >= 0; i--) {
            nar[x] = arr[i];
            x++;

        }
        for (int j = 0; j < nar.length; j++) {
            System.out.print(nar[j] + " ");
        }*/
        int s = 0;
        int e = arr.length - 1;

        while (s < e) {
            int temp = arr[s];
            arr[s] = arr[e];
            arr[e] = temp;

            s++;
            e--;
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

    }
}
