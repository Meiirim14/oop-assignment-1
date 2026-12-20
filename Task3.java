import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CommandHandler handler = new CommandHandler(LockerRoom.createStandard(), true);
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
