import java.util.*;

public class Array {
    public static void main(String[] args) {
        Integer[] nums = {10, 20, 30, 40, 50};
        Integer[] reverseArr = reverseArray(nums);

        System.out.println(Arrays.toString(reverseArr));

        nums = new Integer[] {10, 20, 30, 40, 50};
        System.out.println(linearSearch(nums, 40));

        int[] nums2 = new int[] {8, 3, 6, 1, 9, 2};
        System.out.println(Arrays.toString(findMaxAndMin(nums2)));
        System.out.println(sum(nums2));
    }

    public static Integer[] reverseArray(Integer[] arr) {
        int start = 0, end = arr.length-1; 
        while (start < end) {

            swap(arr, start, end);

            start++;
            end--;
        }

        return arr;
    }

    public static <T> int linearSearch(T[] arr, T target) {
        for(int i = 0; i <= arr.length-1; i++) {
            if(arr[i] == target) {
                return i;
            }
        }

        return -1;
    }

    public static <T> void swap(T[] arr, int i, int j) {
        T temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static int[] findMaxAndMin(int[] arr) {
        if (arr.length < 1) return new int[] {-1, -1};
        int min = 0, max = 0;
        for(int i = 0; i <= arr.length-1; i++) {
            if (arr[i] < arr[min]) {
                min = i;
            }

            if(arr[i] > arr[max]) {
                max = i;
            }
        }

        return new int[] {arr[min], arr[max]};
    }

    public static int sum(int[] arr) {
        int sum = 0;
        for(int ele : arr) {
            sum += ele;
        }

        return sum;
    }
}