import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class IsDuplicate {
    public static void main(String[] args) {
        List<Integer> list = generateList(args.length>0 ? Integer.parseInt(args[0]) : 100);
        System.out.println("List: " + list);
        System.out.println("Contains duplicates: " + containsDuplicates(list));
        System.out.println("Contains duplicates (using Set): " + containsDuplicatesUsingSet(list));
        System.out.println("Contains duplicates (using Stream): " + containsDuplicatesUsingStream(list));
        System.out.println("Contains duplicates (using Sorting): " + containsDuplicatesUsingSorting(list));
        System.out.println();
        System.out.println("Value of first duplicate (using nested loops): " + getValueDuplicates(list));
        System.out.println("Value of first duplicate (using Set): " + getValueDuplicatesUsingSet(list));
        System.out.println("Value of first duplicate (using Stream): " + getValueDuplicatesUsingStream(list));
        System.out.println("Value of first duplicate (using Sorting): " + getValueDuplicatesUsingSorting(list));
    }

    private static List<Integer> generateList(int i) {
        List<Integer> list = new ArrayList<>();
        for (int j = 0; j < i; j++) {
            list.add((int) (Math.random() * 100));
        }
        return list;
    }

    private static String getValueDuplicates(List<Integer> list) {
        for (int i = 0; i < list.size(); i++) {
            for (int j = i + 1; j < list.size(); j++) {
                if (list.get(i).equals(list.get(j))) {
                    return String.valueOf(list.get(i));
                }
            }
        }
        return "No duplicates found";
    }

    private static String getValueDuplicatesUsingSet(List<Integer> list) {
        Set<Integer> set = new HashSet<>();
        for (Integer num : list) {
            if (!set.add(num)) {
                return String.valueOf(num);
            }
        }
        return "No duplicates found";
    }

    private static String getValueDuplicatesUsingStream(List<Integer> list) {
        Set<Integer> seen = new HashSet<>();
        for (Integer num : list) {
            if (!seen.add(num)) {
                return String.valueOf(num);
            }
        }
        return "No duplicates found";
    }

    private static String getValueDuplicatesUsingSorting(List<Integer> list) {
        list.sort(Integer::compareTo);
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i).equals(list.get(i - 1))) {
                return String.valueOf(list.get(i));
            }
        }
        return "No duplicates found";
    }

    private static String containsDuplicates(List<Integer> list) {
        for (int i = 0; i < list.size(); i++) {
            for (int j = i + 1; j < list.size(); j++) {
                if (list.get(i).equals(list.get(j))) {
                    return "Yes";
                }
            }
        }
        return "No";
    }

    private static String containsDuplicatesUsingSet(List<Integer> list) {
        Set<Integer> set = new HashSet<>();
        for (Integer num : list) {
            if (!set.add(num)) {
                return "Yes";
            }
        }
        return "No";
    }

    private static String containsDuplicatesUsingStream(List<Integer> list) {
        return list.stream().distinct().count() < list.size() ? "Yes" : "No";
    }

    private static String containsDuplicatesUsingSorting(List<Integer> list) {
        list.sort(Integer::compareTo);
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i).equals(list.get(i - 1))) {
                return "Yes";
            }
        }
        return "No";
    }
}
