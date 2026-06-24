import java.util.Arrays;

public class TotalSumProblem {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println("Array: " + Arrays.toString(arr));
        System.out.println("Total sum: " + totalSum(arr) + " using simple loop");
        System.out.println("Total sum: " + totalSumUsingForEach(arr) + " using for-each loop");
        System.out.println("Total sum: " + totalSumUsingWhileLoop(arr) + " using while loop");
        System.out.println("Total sum: " + totalSumUsingStream(arr) + " using Stream API");
        System.out.println("Total sum: " + totalSumUsingRecursion(arr, 0) + " using recursion");
        System.out.println("Total sum: " + totalSumUsingParallelStream(arr) + " using parallel Stream");
        System.out.println("Total sum: " + totalSumUsingReduce(arr) + " using reduce method");
        System.out.println("Total sum: " + totalSumUsingCollect(arr) + " using collect method");
    }

    private static int totalSum(int[] arr) {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return sum;
    }

    private static int totalSumUsingForEach(int[] arr) {
        final int[] sum = {0};
        Arrays.stream(arr).forEach(num -> sum[0] += num);
        return sum[0];
    }

    private static int totalSumUsingWhileLoop(int[] arr) {
        int sum = 0;
        int i = 0;
        while (i < arr.length) {
            sum += arr[i];
            i++;
        }
        return sum;
    }

    private static int totalSumUsingStream(int[] arr) {
        return Arrays.stream(arr).sum();
    }

    private static int totalSumUsingRecursion(int[] arr, int index) {
        if (index == arr.length) {
            return 0;
        }
        return arr[index] + totalSumUsingRecursion(arr, index + 1);
    }

    private static int totalSumUsingParallelStream(int[] arr) {
        return Arrays.stream(arr).parallel().sum();
    }

    private static int totalSumUsingReduce(int[] arr) {
        return Arrays.stream(arr).reduce(0, Integer::sum);
    }

    private static int totalSumUsingCollect(int[] arr) {
        return Arrays.stream(arr).boxed().collect(java.util.stream.Collectors.summingInt(Integer::intValue));
    }
    
}