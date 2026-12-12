
import java.util.Random;

/**
 * Runs the Stats program and displays the results.
 */
public class Driver {

    /**
     * Main method of the program.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {

        // Number of values to generate.
        final int VALUES = 10;

        // Create a Stats object.
        Stats stats = new Stats(VALUES);

        // Create a random number generator.
        Random random = new Random();

        // Generate and store 10 random numbers.
        for (int i = 0; i < VALUES; i++) {
            stats.addValue(random.nextInt(100));
        }

        // Display the statistics.
        System.out.println("Numbers stored: ");
        System.out.println(stats);

        System.out.println("Average = " + stats.getAverage());
        System.out.println("Count = " + stats.getCount());
        System.out.println("Total = " + stats.getTotal());
        System.out.println("Minimum value = " + stats.getMinimum());
        System.out.println("Maximum value = " + stats.getMaximum());
    }
}

