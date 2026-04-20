import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class TrainAppTest {
    @Test
    public void testTrainConsistInitialization() {
        // Test that the train consist can be initialized as an empty list
        List<String> trainConsist = new ArrayList<>();
        assertEquals(0, trainConsist.size());
    }
}