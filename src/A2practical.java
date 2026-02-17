import java.util.Arrays;
import java.util.Random;
import java.util.HashMap;
import java.util.Map;

public class A2practical {
    private static final Random random = new Random();

    //IMPROVED SLOW SHUFFLE
    public static int[] slowshuffle(int N) {
        int[] shuffled = new int[N];
        boolean[] isNotPresent = new boolean[N + 1];

        for (int i = 1; i <= N; i++) isNotPresent[i] = true;

        int i = 0;
        while (i < N - 1) {
            int r = 1 + random.nextInt(N);
            if (isNotPresent[r]) {
                shuffled[i] = r;
                isNotPresent[r] = false;
                i++;
            }
        }

        for (int lastNum = 1; lastNum <= N; lastNum++) {
            if (isNotPresent[lastNum]) {
                shuffled[N - 1] = lastNum;
                break;
            }
        }
        return shuffled;
    }

    //BIASED SHUFFLE
    public static int[] biasedshuffle(int N) {
        int[] shuffled = new int[N];
        for (int i = 0; i < N; i++) shuffled[i] = i + 1;

        for (int i = 0; i < N; i++) {
            int r = random.nextInt(N);
            int temp = shuffled[i];
            shuffled[i] = shuffled[r];
            shuffled[r] = temp;
        }
        return shuffled;
    }

    //UNBIASED SHUFFLE
    public static int[] shuffle(int N) {
        int[] B = new int[N];
        for (int b = 0; b < N; b++) B[b] = b + 1;

        for (int b = 0; b < N - 1; b++) {
            int r = b + random.nextInt(N - b);
            int temp = B[b];
            B[b] = B[r];
            B[r] = temp;
        }
        return B;
    }

    //TEST BIAS
    public static void testBias() {
        int N = 3;
        int trials = 60000;

        Map<String, Integer> biasedCounts = new HashMap<>();
        Map<String, Integer> unbiasedCounts = new HashMap<>();

        for (int t = 0; t < trials; t++) {
            String key1 = Arrays.toString(biasedshuffle(N));
            biasedCounts.put(key1, biasedCounts.getOrDefault(key1, 0) + 1);

            String key2 = Arrays.toString(shuffle(N));
            unbiasedCounts.put(key2, unbiasedCounts.getOrDefault(key2, 0) + 1);
        }

        System.out.println("\n=== BIASED SHUFFLE ===");
        for (String key : biasedCounts.keySet()) {
            System.out.println(key + " " + biasedCounts.get(key));
        }

        System.out.println("\n=== UNBIASED SHUFFLE ===");
        for (String key : unbiasedCounts.keySet()) {
            System.out.println(key + " " + unbiasedCounts.get(key));
        }
    }

    public static void main(String[] args) {
        int N = 5;

        System.out.println("Slow Shuffle: " + Arrays.toString(slowshuffle(N)));
        System.out.println("Biased Shuffle: " + Arrays.toString(biasedshuffle(N)));
        System.out.println("Unbiased Shuffle: " + Arrays.toString(shuffle(N)));

        // Run bias test
        testBias();
    }

}
