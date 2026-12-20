import java.util.Scanner;

// Task 4. Input: your barcode (6 digits).
public class Task4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Barcode (6 digits): ");
        String barcode = scanner.nextLine().trim();
        if (!barcode.matches("\\d{6}")) {
            System.out.println("Error: the barcode must have exactly 6 digits");
            return;
        }

        CommandHandler handler = new CommandHandler(LockerRoom.createStandard(), true);
        for (int i = 0; i < 6; i++) {
            int bag = (barcode.charAt(i) - '0' + 1) * 5;
            System.out.println(handler.execute("put S" + (i + 1) + " " + bag));
        }
        System.out.println(handler.execute("take S2"));
        System.out.println(handler.execute("take S5"));
        System.out.println(handler.execute("put S7 40"));
        System.out.println(handler.execute("put S8 15"));
        System.out.println(handler.execute("report"));
    }
}
