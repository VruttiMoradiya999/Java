import java.util.*;

public class SortedRotetedArray {

    public static int SR(int arr[], int si, int ei, int target) {
        if (si > ei) {
            return -1;
        }
        int mid = (si + ei) / 2;

        if (arr[mid] == target) {
            return mid;
        }

        if (arr[si] <= arr[mid]) {

            if (arr[si] <= target && target <= arr[mid]) {
                return SR(arr, si, mid - 1, target);

            } else {
                return SR(arr, mid + 1, ei, target);
            }

        } else {
            if (arr[mid] <= target && arr[ei] >= target) {
                return SR(arr, mid + 1, ei, target);
            } else {
                return SR(arr, si, mid - 1, target);
            }

        }
    }

    public static void main(String args[]) {
        int arr[] = { 4, 5, 6, 7, 0, 1, 2 };
        System.out.println(SR(arr, 0, arr.length - 1, 0));

    }
}
