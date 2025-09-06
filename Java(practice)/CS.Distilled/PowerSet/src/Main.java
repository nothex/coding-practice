import java.util.HashSet;
import java.util.Set;

public class Main {
    public static <T> Set<Set<T>> powerSet(Set<T> flowers) {
        Set<Set<T>> fragrances = new HashSet<>();
        // Start with an empty set
        fragrances.add(new HashSet<>());

        for (T flower : flowers) {
            Set<Set<T>> newFragrances = new HashSet<>();
            for (Set<T> fragrance : fragrances) {
                // Create a new subset by adding the current flower
                Set<T> newFragrance = new HashSet<>(fragrance);
                newFragrance.add(flower);
                newFragrances.add(newFragrance);
            }
            // Add all new subsets to the power set
            fragrances.addAll(newFragrances);
        }

        return fragrances;
    }

    public static void main(String[] args) {
        // Example usage
        Set<String> flowers = Set.of("Rose", "Lily", "Tulip");
        Set<Set<String>> powerSet = powerSet(flowers);

        System.out.println("Power Set:");
        for (Set<String> subset : powerSet) {
            System.out.println(subset);
        }
    }
}
