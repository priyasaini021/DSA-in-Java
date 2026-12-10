 public class ClearRangeOfBits {

    public static int clearRangeOfBits(int n, int i, int j) {

        int a = (~0) << (j + 1);

        int b = (1 << i) - 1;

        int bitMask = a | b;

        return n & bitMask;
    }

    public static void main(String[] args) {

        int n = 31;
        int i = 1;
        int j = 3;

        System.out.println("Original Number: " + n);

        int result = clearRangeOfBits(n, i, j);

        System.out.println("After Clearing Bits: " + result);
    }
}

