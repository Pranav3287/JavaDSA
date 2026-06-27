import java.util.Scanner;

public class Arrayadd {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int arr []=new int[n];

        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int total=0;
        for(int j=0;j<arr.length;j++){
            total += arr[j];
        }
        System.out.println(total);

        /*int largest=0;
        for(int i=0;i<arr.length;i++){
            //largest = arr[i];
            if(largest > arr[i+1]){
                System.out.println(largest);
            }
        }*/
    }
}
