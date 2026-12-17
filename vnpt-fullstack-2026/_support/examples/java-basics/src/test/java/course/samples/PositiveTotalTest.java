package course.samples;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PositiveTotalTest {
    @Test void mixedValues() {
        assertEquals(5, PositiveTotal.calculate(new int[]{2, -1, 3}));
    }
    @Test void emptyArray() {
        assertEquals(0, PositiveTotal.calculate(new int[]{}));
    }
    @Test void negativeValues() {
        assertEquals(0, PositiveTotal.calculate(new int[]{-3, -1}));
    }
}
