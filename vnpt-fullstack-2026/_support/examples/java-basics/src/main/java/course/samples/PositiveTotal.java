package course.samples;

/** Worked teaching example, not a learner submission or the recall solution. */
public final class PositiveTotal {
    private PositiveTotal() { }

    public static int calculate(int[] values) {
        int total = 0;
        for (int value : values) {
            if (value > 0) total += value;
        }
        return total;
    }
}
