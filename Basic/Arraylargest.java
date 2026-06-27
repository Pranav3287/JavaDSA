import java.util.Scanner;

public class Arraylargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int arr []=new int[n];

        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }

        int largest=0;
        for(int i=0;i<arr.length;i++){
            largest = arr[i];
                if(largest <arr[i]){
                    largest=arr[i];
                }
        }
        System.out.println(largest);
    }
}
