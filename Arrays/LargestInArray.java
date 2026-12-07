 public class LargestInArray {

    public static int largest(int numbers[]) {

        int largest = Integer.MIN_VALUE;

        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] > largest) {
                largest = numbers[i];
            }
        }

        return largest;
    }

    public static void main(String[] args) {

        int numbers[] = {2, 8, 10, 5, 15, 3};

        System.out.println("Largest Element: " + largest(numbers));
    }
}
