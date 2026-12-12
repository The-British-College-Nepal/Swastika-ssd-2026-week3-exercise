
import java.util.Arrays;

/**
 * Stores numbers and calculates basic statistics.
 */
public class Stats {

    /** Array used to store numbers. */
    private int[] numbers;

    /** Number of values currently stored. */
    private int count;

    /**
     * Creates a Stats object with a given capacity.
     *
     * @param capacity maximum number of values
     */
    public Stats(int capacity) {
        numbers = new int[capacity];
        count = 0;
    }

    /**
     * Adds a value to the array.
     *
     * @param value number to be added
     */
    public void addValue(int value) {
        numbers[count] = value;
        count++;
    }

    /**
     * Returns the number of values stored.
     *
     * @return number of stored values
     */
    public int getCount() {
        return count;
    }

    /**
     * Finds the largest stored number.
     *
     * @return maximum value
     */
    public int getMaximum() {
        int maximum = numbers[0];

        // Compare each number to find the maximum.
        for (int i = 1; i < count; i++) {
            if (numbers[i] > maximum) {
                maximum = numbers[i];
            }
        }

        return maximum;
    }

    /**
     * Finds the smallest stored number.
     *
     * @return minimum value
     */
    public int getMinimum() {
        int minimum = numbers[0];

        // Compare each number to find the minimum.
        for (int i = 1; i < count; i++) {
            if (numbers[i] < minimum) {
                minimum = numbers[i];
            }
        }

        return minimum;
    }

    /**
     * Calculates the total of all stored numbers.
     *
     * @return sum of all numbers
     */
    public int getTotal() {
        int total = 0;

        // Add all stored values together.
        for (int i = 0; i < count; i++) {
            total += numbers[i];
        }

        return total;
    }

    /**
     * Calculates the average of stored numbers.
     *
     * @return average value
     */
    public double getAverage() {
        return getTotal() / (double) count;
    }

    /**
     * Converts the stored numbers into a String.
     *
     * @return numbers as a String
     */
    @Override
    public String toString() {
        return Arrays.toString(Arrays.copyOf(numbers, count));
    }
}
