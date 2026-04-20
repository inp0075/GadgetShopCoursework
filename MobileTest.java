import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MobileTest {

    private Mobile mobile;

    @BeforeEach
    public void setUp() {
        mobile = new Mobile("iPhone", 500, 200, "Medium", 10);
    }

    @AfterEach
    public void tearDown() {
        mobile = null;
    }

    // =========================
    // TEST 1
    // =========================
    @Test
    public void testMakeCallReducesCredit() {

        mobile.makeCall("12345", 5);

        assertEquals(5, mobile.getCreditMinutes());
    }

    // =========================
    // TEST 2
    // =========================
    @Test
    public void testAddCreditIncreasesCredit() {

        mobile.addCredit(10);

        assertEquals(20, mobile.getCreditMinutes());
    }

    // =========================
    // TEST 3
    // =========================
    @Test
    public void testToStringContainsModelName() {

        assertTrue(mobile.toString().contains("iPhone"));
    }

    // =========================
    // TEST 4
    // =========================
    @Test
    public void testMakeCallWithTooMuchDurationDoesNotChangeCredit() {

        mobile.makeCall("12345", 50);

        assertEquals(10, mobile.getCreditMinutes());
    }
}

