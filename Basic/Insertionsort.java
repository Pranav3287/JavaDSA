import java.util.Scanner;

public class Insertionsort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        
        //Insertion sort
        for(int i=1;i<arr.length;i++){
            int current=arr[i];
            int j=i-1;

            while(j>=0 && current<arr[j]){
                arr[j+1]=arr[j];
                j--;
            }

            //placement of remaing
            arr[j+1]=current;
        }
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }        
    }
}
