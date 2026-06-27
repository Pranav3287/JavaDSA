
import java.util.Scanner;

public class Occurancearray {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int arr[] = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        int occ = 0;
        int number = 0;
        int freq=0;
        for(int i=0;i<arr.length;i++){
            
            for(int j=0;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    freq++;
                    //number = arr[i];
                }
            }
            if(freq>occ){
                occ=freq;
                number=arr[i];
            }
            freq=0;
        }
        System.out.println(occ);
        System.out.println(number);
    }
}
