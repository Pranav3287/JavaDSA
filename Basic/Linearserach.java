
import java.util.Scanner;

public class Linearserach {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int arr[] = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        int target = sc.nextInt();
        for (int j = 0; j < arr.length; j++) {
            if (target == arr[j]) {
                System.out.println("Number is found at index : " + j);
            }
        }

    }
}
