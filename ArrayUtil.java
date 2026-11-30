import java.util.Arrays;
import java.util.Scanner;

public class ArrayUtil {

    /**
     * Prints all positive elements of the given integer array.
     *
     * @param n input integer array
     */
    public static void printPositive(int[] n) {
        if (n == null) {
            System.out.println("Array is null");
            return;
        }
        for (int value : n) {
            if (value > 0) {
                System.out.println(value);
            }
        }
    }

    /**
     * Prints elements of the given short array in reverse order.
     *
     * @param s input short array
     */
    public static void printReverse(short[] s) {
        if (s == null) {
            System.out.println("Array is null");
            return;
        }
        for (int i = s.length - 1; i >= 0; i--) {
            System.out.println(s[i]);
        }
    }

    /**
     * Finds and prints the largest element of the given long array.
     *
     * @param l input long array
     */
    public static void printMax(long[] l) {
        if (l == null || l.length == 0) {
            System.out.println("Array is empty or null");
            return;
        }
        long max = l[0];
        for (int i = 1; i < l.length; i++) {
            if (l[i] > max) {
                max = l[i];
            }
        }
        System.out.println(max);
    }

    /**
     * Finds and prints the smallest element of the given float array.
     *
     * @param f input float array
     */
    public static void printMin(float[] f) {
        if (f == null || f.length == 0) {
            System.out.println("Array is empty or null");
            return;
        }
        float min = f[0];
        for (int i = 1; i < f.length; i++) {
            if (f[i] < min) {
                min = f[i];
            }
        }
        System.out.println(min);
    }

    /**
     * Copies elements from source array n into destination array m.
     *
     * @param n source integer array
     * @param m destination integer array (must have length >= n.length)
     */
    public static void copyArray(int[] n, int[] m) {
        if (n == null || m == null || m.length < n.length) {
            System.out.println("Invalid arrays for copying");
            return;
        }
        for (int i = 0; i < n.length; i++) {
            m[i] = n[i];
        }
        System.out.println(Arrays.toString(m));
    }

    /**
     * Creates a third array containing the element-wise sum of two equal-length arrays
     * and prints the resulting array.
     *
     * @param array1 first integer array
     * @param array2 second integer array
     * @return resulting sum array, or null if lengths differ or arrays are null
     */
    public static int[] sumArrays(int[] array1, int[] array2) {
        if (array1 == null || array2 == null || array1.length != array2.length) {
            System.out.println("Arrays must be non-null and of equal length");
            return null;
        }
        int[] result = new int[array1.length];
        for (int i = 0; i < array1.length; i++) {
            result[i] = array1[i] + array2[i];
        }
        System.out.println(Arrays.toString(result));
        return result;
    }

    /**
     * Counts how many times integer k appears in the given array and prints the count.
     *
     * @param array input integer array
     * @param k     target integer value
     * @return number of occurrences of k
     */
    public static int countOccurrences(int[] array, int k) {
        if (array == null) {
            System.out.println(0);
            return 0;
        }
        int count = 0;
        for (int value : array) {
            if (value == k) {
                count++;
            }
        }
        System.out.println(count);
        return count;
    }

    /**
     * Prints all unique index-based triples (i < j < k) of elements from the array.
     *
     * @param array input integer array
     */
    public static void printTriples(int[] array) {
        if (array == null || array.length < 3) {
            System.out.println("Not enough elements for triples");
            return;
        }
        for (int i = 0; i < array.length - 2; i++) {
            for (int j = i + 1; j < array.length - 1; j++) {
                for (int l = j + 1; l < array.length; l++) {
                    System.out.println("{" + array[i] + ", " + array[j] + ", " + array[l] + "}");
                }
            }
        }
    }

    /**
     * Sorts the given integer array in descending order and prints it.
     *
     * @param array input integer array
     */
    public static void sortDescending(int[] array) {
        if (array == null) {
            return;
        }
        for (int i = 0; i < array.length - 1; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[j] > array[i]) {
                    int temp = array[i];
                    array[i] = array[j];
                    array[j] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(array));
    }

    /**
     * Rearranges elements so that odd numbers appear at the end while preserving relative order.
     *
     * @param array input integer array
     */
    public static void moveOddsToEnd(int[] array) {
        if (array == null) {
            return;
        }
        int[] result = new int[array.length];
        int index = 0;

        for (int value : array) {
            if (value % 2 == 0) {
                result[index++] = value;
            }
        }
        for (int value : array) {
            if (value % 2 != 0) {
                result[index++] = value;
            }
        }

        System.arraycopy(result, 0, array, 0, array.length);
        System.out.println(Arrays.toString(array));
    }

    /**
     * Removes all zeros from the given double array and prints the resulting array.
     *
     * @param array input double array
     * @return new array without zero elements
     */
    public static double[] removeZeros(double[] array) {
        if (array == null) {
            return new double[0];
        }
        int nonZeroCount = 0;
        for (double value : array) {
            if (value != 0.0) {
                nonZeroCount++;
            }
        }

        double[] result = new double[nonZeroCount];
        int index = 0;
        for (double value : array) {
            if (value != 0.0) {
                result[index++] = value;
            }
        }

        System.out.println(Arrays.toString(result));
        return result;
    }

    /**
     * Finds and prints the longest contiguous non-decreasing subarray.
     *
     * @param array input integer array
     */
    public static void printLongestIncreasingSubsequence(int[] array) {
        if (array == null || array.length == 0) {
            System.out.println("{}");
            return;
        }

        int maxLen = 1;
        int maxStart = 0;
        int currentLen = 1;
        int currentStart = 0;

        for (int i = 1; i < array.length; i++) {
            if (array[i] >= array[i - 1]) {
                currentLen++;
            } else {
                currentLen = 1;
                currentStart = i;
            }

            if (currentLen > maxLen) {
                maxLen = currentLen;
                maxStart = currentStart;
            }
        }

        int[] longest = Arrays.copyOfRange(array, maxStart, maxStart + maxLen);
        System.out.println(Arrays.toString(longest));
    }

    /**
     * Reads a binary array (0s and 1s) from console and prints its decimal value.
     *
     * @param scanner Scanner instance for console input
     * @return decimal value of the binary array
     */
    public static int binaryArrayToDecimal(Scanner scanner) {
        System.out.println("Enter length of binary array:");
        int size = scanner.nextInt();
        int[] bits = new int[size];

        System.out.println("Enter binary digits (0 or 1):");
        for (int i = 0; i < size; i++) {
            bits[i] = scanner.nextInt();
        }

        return binaryArrayToDecimal(bits);
    }

    /**
     * Converts an array of binary digits (0s and 1s) into its decimal representation and prints it.
     *
     * @param bits array containing binary digits (0 or 1)
     * @return decimal value
     */
    public static int binaryArrayToDecimal(int[] bits) {
        if (bits == null || bits.length == 0) {
            System.out.println(0);
            return 0;
        }
        int decimal = 0;
        for (int bit : bits) {
            decimal = decimal * 2 + bit;
        }
        System.out.println(decimal);
        return decimal;
    }

    /**
     * Prints all elements strictly above the main diagonal of a matrix.
     *
     * @param matrix 2D integer array
     */
    public static void printAboveMainDiagonal(int[][] matrix) {
        if (matrix == null || matrix.length == 0) {
            return;
        }
        for (int i = 0; i < matrix.length; i++) {
            for (int j = i + 1; j < matrix[i].length; j++) {
                System.out.println(matrix[i][j]);
            }
        }
    }

    /**
     * Transposes a square matrix across its main diagonal and prints the result.
     *
     * @param matrix square 2D integer array
     */
    public static void transposeSquareMatrix(int[][] matrix) {
        if (matrix == null || matrix.length == 0) {
            return;
        }
        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < matrix[i].length; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
        for (int[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }
    }

    /**
     * Prints "YES" if the sum of elements in every row of the square matrix is even,
     * and "NO" otherwise.
     *
     * @param matrix square 2D integer array
     */
    public static void checkAllRowsEvenSum(int[][] matrix) {
        if (matrix == null || matrix.length == 0) {
            System.out.println("NO");
            return;
        }
        for (int[] row : matrix) {
            int rowSum = 0;
            for (int value : row) {
                rowSum += value;
            }
            if (rowSum % 2 != 0) {
                System.out.println("NO");
                return;
            }
        }
        System.out.println("YES");
    }

    public static void main(String[] args) {
        // 1
        printPositive(new int[]{-3, 0, 4, -1, 9});

        // 2
        printReverse(new short[]{2, 5, 7});

        // 3
        printMax(new long[]{12L, 95L, -4L, 43L});

        // 4
        printMin(new float[]{4.5f, -1.2f, 0.3f, 8.1f});

        // 5
        int[] src = {1, 2, 3, 4};
        int[] dst = new int[src.length];
        copyArray(src, dst);

        // 6
        sumArrays(new int[]{1, 5, 6, 4, 7}, new int[]{7, 4, 2, 3, 5});

        // 7
        countOccurrences(new int[]{1, 5, 6, 4, 5}, 5);

        // 8
        printTriples(new int[]{1, 5, 6, 4});

        // 9
        sortDescending(new int[]{4, 1, 9, 2, 7});

        // 10
        moveOddsToEnd(new int[]{1, 5, 6, 4, 9, 7, 1});

        // 11
        removeZeros(new double[]{1, 0, 6, 4, 9, 0, 0});

        // 12
        printLongestIncreasingSubsequence(new int[]{1, 5, 6, 4, 9, 0, 4, 7, 7, 9, 1});

        // 13
        binaryArrayToDecimal(new int[]{1, 1, 0, 0, 1, 1});

        // 14
        int[][] sampleMatrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        printAboveMainDiagonal(sampleMatrix);

        // 15
        transposeSquareMatrix(sampleMatrix);

        // 16
        int[][] evenRowsMatrix = {
                {1, -1, 0, 0},
                {2, -2, 1, -1},
                {9, 7, 1, -17}
        };
        checkAllRowsEvenSum(evenRowsMatrix);

        int[][] notAllEvenRowsMatrix = {
                {1, 2, 0, 0},
                {2, -2, 1, -1},
                {9, 7, 1, -17}
        };
        checkAllRowsEvenSum(notAllEvenRowsMatrix);
    }
}
