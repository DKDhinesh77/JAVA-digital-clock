import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class ClockTests {

    @Autowired
    private ClockController clockController;

    @Test
    public void testGetCurrentTime() {
        ResponseEntity<String> response = clockController.getCurrentTime();
        assertEquals(200, response.getStatusCodeValue());
    }
}