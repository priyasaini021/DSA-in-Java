 import java.util.Arrays;

public class InbuiltSort {
    public static void main(String[] args) {
        int arr[] = {5, 4, 1, 3, 2};

        // Inbuilt Sort
        Arrays.sort(arr);

        System.out.println("Sorted Array:");

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}

