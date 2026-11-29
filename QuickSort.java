import java.util.*;

public class QuickSort {

    public static void printArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void QuickSort(int arr[], int si, int ei) {
        if (si >= ei) {
            return;
        }
        int pivot = arr[ei];
        int count = si;
        for (int i = si; i <= ei; i++) {

            if (pivot > arr[i]) {
                int temp = arr[i];
                arr[i] = arr[count];
                arr[count] = temp;
                count++;
            }

        }
        int temp = arr[count];
        arr[count] = arr[ei];
        arr[ei] = temp;

        QuickSort(arr, si, count - 1);
        QuickSort(arr, count + 1, ei);
    }

    public static void main() {
        int arr[] = { 9, 5, 6, 2, 7, 3, 1, 4 };
        QuickSort(arr, 0, arr.length - 1);
        printArr(arr);
    }
}
// {2, 3, 1, 4, 7, 5, 6, 9}