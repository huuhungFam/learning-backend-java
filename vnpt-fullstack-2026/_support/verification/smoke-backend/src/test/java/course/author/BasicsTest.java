package course.author;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
class BasicsTest {
 static int positives(int[] values) {int sum=0;for(int value:values)if(value>0)sum+=value;return sum;}
 @Test void mixed(){assertEquals(5,positives(new int[]{2,-1,3}));}
 @Test void empty(){assertEquals(0,positives(new int[]{}));}
 @Test void negative(){assertEquals(0,positives(new int[]{-2,-1}));}
}
