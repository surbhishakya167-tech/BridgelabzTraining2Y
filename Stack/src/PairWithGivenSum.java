import java.util.HashSet;
import java.util.Set;

public class PairWithGivenSum {
    public static void main(String[] args) {
        int[] arr = {2, 7, 11, 15};
        int target = 9;
        Set<Integer> seen = new HashSet<>();
        boolean found = false;

        for (int value : arr) {
            if (seen.contains(target - value)) {
                found = true;
                break;
            }
            seen.add(value);
        }

        System.out.println(found ? "Pair found" : "Pair not found");
    }
}
