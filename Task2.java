import java.util.Scanner;

// Task 2. Commands: put <name> <bag>, take <name>, status, exit.
public class Task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CommandHandler handler = new CommandHandler(LockerRoom.createStandard(), false);
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            if (line.trim().equals("exit")) {
                break;
            }
            String result = handler.execute(line);
            if (!result.isEmpty()) {
                System.out.println(result);
            }
        }
    }
}
