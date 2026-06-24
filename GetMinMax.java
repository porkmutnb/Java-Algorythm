import java.util.List;

public class GetMinMax {
    public static void main(String[] args) {
        List<Integer> list = generateList(args.length > 0 ? Integer.parseInt(args[0]) : 10);
        System.out.println("List: " + list);
        System.out.println("Minimum: " + getMin(list));
        System.out.println("Maximum: " + getMax(list));
        System.out.println();
        System.out.println("Minimum (using Stream): " + getMinUsingStream(list));
        System.out.println("Maximum (using Stream): " + getMaxUsingStream(list));
        System.out.println();
        System.out.println("Minimum (using Sorting): " + getMinUsingSorting(list));
        System.out.println("Maximum (using Sorting): " + getMaxUsingSorting(list));
        System.out.println();
        System.out.println("Minimum (using Collections): " + getMinUsingCollections(list));
        System.out.println("Maximum (using Collections): " + getMaxUsingCollections(list));
        System.out.println();
        System.out.println("Minimum (using Reduce): " + getMinUsingReduce(list));
        System.out.println("Maximum (using Reduce): " + getMaxUsingReduce(list));
        System.out.println();
        System.out.println("Minimum (using Parallel Stream): " + getMinUsingParallelStream(list));
        System.out.println("Maximum (using Parallel Stream): " + getMaxUsingParallelStream(list));
        System.out.println();
        System.out.println("Minimum (using Custom Comparator): " + getMinUsingCustomComparator(list));
        System.out.println("Maximum (using Custom Comparator): " + getMaxUsingCustomComparator(list));
        System.out.println();
        System.out.println("Minimum (using ForEach): " + getMinUsingForEach(list));
        System.out.println("Maximum (using ForEach): " + getMaxUsingForEach(list));
        System.out.println();
        System.out.println("Minimum (using Recursion): " + getMinUsingRecursion(list, 0));
        System.out.println("Maximum (using Recursion): " + getMaxUsingRecursion(list, 0));
        System.out.println();
        System.out.println("Minimum (using Divide and Conquer): " + getMinUsingDivideAndConquer(list, 0, list.size() - 1));
        System.out.println("Maximum (using Divide and Conquer): " + getMaxUsingDivideAndConquer(list, 0, list.size() - 1));
    }

    private static List<Integer> generateList(int i) {
        List<Integer> list = new java.util.ArrayList<>();
        for (int j = 0; j < i; j++) {
            list.add((int) (Math.random() * 100));
        }
        return list;
    }

    private static int getMin(List<Integer> list) {
        int min = list.get(0);
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i) < min) {
                min = list.get(i);
            }
        }
        return min;
    }

    private static int getMax(List<Integer> list) {
        int max = list.get(0);
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i) > max) {
                max = list.get(i);
            }
        }
        return max;
    }

    private static int getMinUsingStream(List<Integer> list) {
        return list.stream().min(Integer::compareTo).orElseThrow();
    }

    private static int getMaxUsingStream(List<Integer> list) {
        return list.stream().max(Integer::compareTo).orElseThrow();
    }

    private static int getMinUsingSorting(List<Integer> list) {
        list.sort(Integer::compareTo);
        return list.get(0);
    }

    private static int getMaxUsingSorting(List<Integer> list) {
        list.sort(Integer::compareTo);
        return list.get(list.size() - 1);
    }

    private static int getMinUsingCollections(List<Integer> list) {
        return java.util.Collections.min(list);
    }

    private static int getMaxUsingCollections(List<Integer> list) {
        return java.util.Collections.max(list);
    }

    private static int getMinUsingReduce(List<Integer> list) {
        return list.stream().reduce(Integer::min).orElseThrow();
    }

    private static int getMaxUsingReduce(List<Integer> list) {
        return list.stream().reduce(Integer::max).orElseThrow();
    }

    private static int getMinUsingParallelStream(List<Integer> list) {
        return list.parallelStream().min(Integer::compareTo).orElseThrow();
    }

    private static int getMaxUsingParallelStream(List<Integer> list) {
        return list.parallelStream().max(Integer::compareTo).orElseThrow();
    }

    private static int getMinUsingCustomComparator(List<Integer> list) {
        return list.stream().min((a, b) -> Integer.compare(a, b)).orElseThrow();
    }

    private static int getMaxUsingCustomComparator(List<Integer> list) {
        return list.stream().max((a, b) -> Integer.compare(a, b)).orElseThrow();
    }

    private static int getMinUsingForEach(List<Integer> list) {
        final int[] min = {list.get(0)};
        list.forEach(num -> {
            if (num < min[0]) {
                min[0] = num;
            }
        });
        return min[0];
    }

    private static int getMaxUsingForEach(List<Integer> list) {
        final int[] max = {list.get(0)};
        list.forEach(num -> {
            if (num > max[0]) {
                max[0] = num;
            }
        });
        return max[0];
    }

    private static int getMinUsingRecursion(List<Integer> list, int index) {
        if (index == list.size() - 1) {
            return list.get(index);
        }
        int minOfRest = getMinUsingRecursion(list, index + 1);
        return Math.min(list.get(index), minOfRest);
    }

    private static int getMaxUsingRecursion(List<Integer> list, int index) {
        if (index == list.size() - 1) {
            return list.get(index);
        }
        int maxOfRest = getMaxUsingRecursion(list, index + 1);
        return Math.max(list.get(index), maxOfRest);
    }

    private static int getMinUsingDivideAndConquer(List<Integer> list, int left, int right) {
        if (left == right) {
            return list.get(left);
        }
        int mid = left + (right - left) / 2;
        int minLeft = getMinUsingDivideAndConquer(list, left, mid);
        int minRight = getMinUsingDivideAndConquer(list, mid + 1, right);
        return Math.min(minLeft, minRight);
    }

    private static int getMaxUsingDivideAndConquer(List<Integer> list, int left, int right) {
        if (left == right) {
            return list.get(left);
        }
        int mid = left + (right - left) / 2;
        int maxLeft = getMaxUsingDivideAndConquer(list, left, mid);
        int maxRight = getMaxUsingDivideAndConquer(list, mid + 1, right);
        return Math.max(maxLeft, maxRight);
    }
}
