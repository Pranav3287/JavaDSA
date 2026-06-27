import java.util.Scanner;

public class Arraymin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int arr []=new int[n];

        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }

        int min=0;
        for(int i=0;i<arr.length;i++){
            min = arr[i];
                if(min >arr[i]){
                    min=arr[i];
                }
        }
        System.out.println(min);
    }
}
