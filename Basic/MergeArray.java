
import java.util.Scanner;

public class MergeArray {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int s = sc.nextInt();
        int nums1[] = {3, 5, 70, 0, 0};
        int nums2[] = {2, 5, 7, 8};
        int m = nums1.length;
        int n = nums2.length;
        int i = m - 1;
        int j = n - 1;
        int idx = nums1.length - 1;
        while (i >= 0 && j >= 0) {
            if (nums1[i] == nums2[j]) {
                nums1[idx] = nums2[i];
                i--;
            } else {
                nums1[idx] = nums2[j];
                j--;
            }
            idx++;
        }
        while (j >= 0) {
            nums1[idx] = nums2[i];
            j--;
            idx--;
        }
    }

}
