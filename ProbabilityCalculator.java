import java.util.*;

public class ProbabilityCalculator {

    public static int rollDice(int numDice, int numSides) {
        Random random = new Random();
        int total = 0;

        for (int i = 0; i < numDice; i++) {
            total += random.nextInt(numSides) + 1;
        }

        return total;
    }

    public static List<Integer> simulateRolls(int numDice, int numSides, int numRolls) {
        List<Integer> results = new ArrayList<>();

        for (int i = 0; i < numRolls; i++) {
            results.add(rollDice(numDice, numSides));
        }

        return results;
    }

    public static Map<Integer, Double> calculateProbabilityDistribution(List<Integer> results) {

        Map<Integer, Integer> frequencyMap = new TreeMap<>();

        for (int result : results) {
            frequencyMap.put(result,
                    frequencyMap.getOrDefault(result, 0) + 1);
        }

        Map<Integer, Double> probabilityMap = new TreeMap<>();

        int totalRolls = results.size();

        for (Map.Entry<Integer, Integer> entry : frequencyMap.entrySet()) {
            double probability =
                    (double) entry.getValue() / totalRolls;

            probabilityMap.put(entry.getKey(), probability);
        }

        return probabilityMap;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Dice Probability Distribution Simulator");
        System.out.print("Enter number N of sides on each dice: ");
        int N = scanner.nextInt();
        System.out.print("Enter number M of dice to roll: ");
        int M = scanner.nextInt();
        System.out.print("Enter number K of simulations: ");
        int K = scanner.nextInt();

        List<Integer> results = simulateRolls(M, N, K);
        Map<Integer, Double> probabilities = calculateProbabilityDistribution(results);

        System.out.println("\nProbability Distribution:");

        for (Map.Entry<Integer, Double> entry : probabilities.entrySet()) {
            System.out.printf(
                    "Sum = %2d  Probability = %.4f%n",
                    entry.getKey(),
                    entry.getValue()
            );
        }

        scanner.close();
    }
}
