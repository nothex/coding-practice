public class Main {
    private static double[][] memo;

    // Function to calculate binomial probability with memoization
    public static double binomial(int N, int k, double p) {
        // Initialize the memoization table if it's not already initialized
        memo = new double[N + 1][k + 1];
        // Fill memo table with an uncomputed flag (e.g., -1)
        for (int i = 0; i <= N; i++) {
            for (int j = 0; j <= k; j++) {
                memo[i][j] = -1.0;  // Indicates value not yet computed
            }
        }
        // Call the helper function to compute with memoization
        return binomialMemo(N, k, p);
    }

    // Helper function that performs the recursive computation with memoization
    private static double binomialMemo(int N, int k, double p) {
        // Base case: no trials, only 1 way to have 0 successes
        if (N == 0) {
            return (k == 0) ? 1.0 : 0.0;
        }
        // If k is negative, return 0 (impossible case)
        if (k < 0) {
            return 0.0;
        }

        // Check if the value has already been computed
        if (memo[N][k] != -1.0) {
            return memo[N][k];  // Return the memoized value
        }

        // Compute the value and store it in the memoization table
        memo[N][k] = (1.0 - p) * binomialMemo(N - 1, k, p) + p * binomialMemo(N - 1, k - 1, p);
        return memo[N][k];  // Return the computed value
    }

    public static void main(String[] args) {
        int N = 100;   // Number of trials
        int k = 50;   // Number of successes
        double p = 0.5;  // Probability of success

        // Calculate the binomial probability and print it
        System.out.println("Binomial Probability: " + binomial(N, k, p));
    }
}
