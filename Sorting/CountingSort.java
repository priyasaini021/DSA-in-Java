 public class CountingSort {
 public static void countingSort(int arr[]) {

        // Find maximum element
        int largest = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            largest = Math.max(largest, arr[i]);
        }

        // Create count array
        int count[] = new int[largest + 1];

        // Store frequency
        for (int i = 0; i < arr.length; i++) {
            count[arr[i]]++;
        }

        // Sort the original array
        int j = 0;

        for (int i = 0; i < count.length; i++) {

            while (count[i] > 0) {

                arr[j] = i;
                j++;

                count[i]--;
            }
        }
    }

    public static void main(String[] args) {

        int arr[] = {1, 4, 1, 3, 2, 4, 3};

        countingSort(arr);

        System.out.println("Sorted Array:");

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
