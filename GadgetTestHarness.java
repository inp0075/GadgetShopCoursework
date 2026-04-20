
public class GadgetTestHarness {

    public static void main(String[] args) {

        System.out.println("Running Gadget Tests...\n");

        testMobileMakeCall();
        testMobileAddCredit();
        testMP3DownloadMusic();
        testMP3DeleteMusic();
        testToString();

        System.out.println("\nAll tests completed.");
    }

    // ===============================
    // MOBILE TESTS
    // ===============================

    private static void testMobileMakeCall() {

        Mobile m = new Mobile("iPhone", 500, 200, "Medium", 10);

        m.makeCall("12345", 5);

        if (m.getCreditMinutes() == 5) {
            System.out.println("PASS: makeCall reduces credit");
        } else {
            System.out.println("FAIL: makeCall (expected 5, got "
                    + m.getCreditMinutes() + ")");
        }
    }

    private static void testMobileAddCredit() {

        Mobile m = new Mobile("Samsung", 400, 180, "Small", 5);

        m.addCredit(10);

        if (m.getCreditMinutes() == 15) {
            System.out.println("PASS: addCredit increases credit");
        } else {
            System.out.println("FAIL: addCredit (expected 15, got "
                    + m.getCreditMinutes() + ")");
        }
    }

    // ===============================
    // MP3 TESTS
    // ===============================

    private static void testMP3DownloadMusic() {

        MP3 mp3 = new MP3("Sony", 150, 120, "Compact", 100);

        mp3.downloadMusic(30);

        if (mp3.getAvailableMemory() == 70) {
            System.out.println("PASS: downloadMusic reduces memory");
        } else {
            System.out.println("FAIL: downloadMusic (expected 70, got "
                    + mp3.getAvailableMemory() + ")");
        }
    }

    private static void testMP3DeleteMusic() {

        MP3 mp3 = new MP3("Sony", 150, 120, "Compact", 50);

        mp3.deleteMusic(20);

        if (mp3.getAvailableMemory() == 70) {
            System.out.println("PASS: deleteMusic increases memory");
        } else {
            System.out.println("FAIL: deleteMusic (expected 70, got "
                    + mp3.getAvailableMemory() + ")");
        }
    }

    // ===============================
    // GENERAL TEST
    // ===============================

    private static void testToString() {

        Mobile m = new Mobile("Nokia", 200, 150, "Medium", 20);

        if (m.toString().contains("Nokia")) {
            System.out.println("PASS: toString contains model name");
        } else {
            System.out.println("FAIL: toString does not contain model name");
        }
    }
}
