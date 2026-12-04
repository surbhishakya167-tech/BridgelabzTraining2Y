import java.util.HashSet;
import java.util.Set;

public class LongestConsecutiveSequence {
    public static void main(String[] args) {
        int[] arr = {100, 4, 200, 1, 3, 2};
        Set<Integer> set = new HashSet<>();

        for (int value : arr) set.add(value);

        int longest = 0;
        for (int value : set) {
            if (value == Integer.MIN_VALUE || !set.contains(value - 1)) {
                int current = value;
                int count = 1;

                while (current != Integer.MAX_VALUE && set.contains(current + 1)) {
                    current++;
                    count++;
                }
                longest = Math.max(longest, count);
            }
        }
        System.out.println(longest);
    }
}
