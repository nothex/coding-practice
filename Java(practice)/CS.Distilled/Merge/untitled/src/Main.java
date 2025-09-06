import java.util.ArrayList;
import java.util.List;

public class Main {
    public static List<Integer> merge(List<Integer> sea, List<Integer> fresh) {
        List<Integer> result = new ArrayList<>();

        // Index pointers for both lists
        int seaIndex = 0;
        int freshIndex = 0;

        // While both lists have elements remaining
        while (seaIndex < sea.size() && freshIndex < fresh.size()) {
            if (sea.get(seaIndex) > fresh.get(freshIndex)) {
                result.add(sea.get(seaIndex));
                seaIndex++; // Move to the next item in `sea`
            } else {
                result.add(fresh.get(freshIndex));
                freshIndex++; // Move to the next item in `fresh`
            }
        }

        // Append any remaining items from `sea`
        while (seaIndex < sea.size()) {
            result.add(sea.get(seaIndex));
            seaIndex++;
        }

        // Append any remaining items from `fresh`
        while (freshIndex < fresh.size()) {
            result.add(fresh.get(freshIndex));
            freshIndex++;
        }

        return result;
    }

    public static void main(String[] args) {
        // Example usage
        List<Integer> sea = List.of(10, 8, 6, 4, 2); // Descending order
        List<Integer> fresh = List.of(9, 7, 5, 3, 1); // Descending order

        List<Integer> mergedResult = merge(sea, fresh);
        System.out.println(mergedResult);
    }
}
