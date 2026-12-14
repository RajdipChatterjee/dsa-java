import java.util.*;

public class Array {
    public static void main(String[] args) {
        Integer[] nums = {10, 20, 30, 40, 50};
        Integer[] reverseArr = reverseArray(nums);

        System.out.println(Arrays.toString(reverseArr));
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

    public static <T> void swap(T[] arr, int i, int j) {
        T temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}