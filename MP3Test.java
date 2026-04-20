import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MP3Test {

    private MP3 mp3;

    @BeforeEach
    public void setUp() {
        mp3 = new MP3("Sony", 150, 120, "Compact", 100);
    }

    @AfterEach
    public void tearDown() {
        mp3 = null;
    }

    // =========================
    // TEST 1
    // =========================
    @Test
    public void testDownloadMusicReducesMemory() {

        mp3.downloadMusic(30);

        assertEquals(70, mp3.getAvailableMemory());
    }

    // =========================
    // TEST 2
    // =========================
    @Test
    public void testDeleteMusicIncreasesMemory() {

        mp3.downloadMusic(40);   // memory becomes 60
        mp3.deleteMusic(20);     // memory should become 80

        assertEquals(80, mp3.getAvailableMemory());
    }

    // =========================
    // TEST 3
    // =========================
    @Test
    public void testDownloadTooMuchMusicDoesNotChangeMemory() {

        mp3.downloadMusic(200);  // more than available

        assertEquals(100, mp3.getAvailableMemory());
    }

    // =========================
    // TEST 4
    // =========================
    @Test
    public void testToStringContainsModelName() {

        assertTrue(mp3.toString().contains("Sony"));
    }
}



    