// Task 5. Every test starts with the standard room (10, 20, 20, 30, 50, 80).
// The result of a test is compared with the LAST line printed by the LAST command.
public class Task5 {
    private static int number = 0;
    private static int passed = 0;

    private static void test(String expected, String... commands) {
        CommandHandler handler = new CommandHandler(LockerRoom.createStandard(), true);
        String actual = "";
        try {
            for (String command : commands) {
                actual = handler.execute(command);
            }
            String[] lines = actual.split("\n");
            actual = lines[lines.length - 1];
        } catch (Exception e) {
            actual = "The program crashed: " + e;
        }
        boolean ok = expected.equals(actual);
        number++;
        if (ok) {
            passed++;
        }
        System.out.printf("%-3d %-36s %-44s %-44s %s%n", number,
                String.join("; ", commands), expected, actual, ok ? "PASS" : "FAIL");
    }

    public static void main(String[] args) {
        System.out.printf("%-3s %-36s %-44s %-44s %s%n", "#", "Input", "Expected", "Actual", "Result");

        // normal cases
        test("Aliya -> locker 2 (20 l)", "put Aliya 15");
        test("Dias -> locker 4 (30 l)", "put Aliya 15", "put Dias 25");
        test("Aliya took the bag from locker 2", "put Aliya 15", "take Aliya");
        test("Dias: locker 4", "put Dias 25", "where Dias");
        test("Occupied volume: 70 l (bags 58 l, empty 12 l)",
                "put Aliya 15", "put Dias 25", "put Erlan 18", "report");

        // edge cases
        test("Aliya -> locker 2 (20 l)", "put Aliya 20");            // bag exactly fills a locker
        test("Aliya -> locker 1 (10 l)", "put Aliya 1");             // smallest bag
        test("Timur -> locker 6 (80 l)", "put Timur 80");            // biggest locker
        test("Bob -> locker 3 (20 l)", "put Aliya 20", "put Bob 20"); // same size: smaller number first
        test("Bob -> locker 2 (20 l)", "put Aliya 15", "take Aliya", "put Bob 15"); // locker is reused

        // wrong input
        test("Error: a bag must have 1-100 l", "put Erlan 120");
        test("Error: a bag must have 1-100 l", "put Erlan 0");
        test("Error: a bag size must be a whole number", "put Erlan abc");
        test("Error: no free locker for Timur", "put Timur 90");
        test("Error: Aliya already has a locker", "put Aliya 15", "put Aliya 5");
        test("Error: Bob has no locker", "take Bob");
        test("Error: Bob has no locker", "where Bob");
        test("Error: usage: put <name> <bagSize>", "put Aliya");
        test("Error: unknown command: fly", "fly Aliya");

        System.out.println();
        System.out.println("Passed " + passed + " of " + number);
    }
}
