import java.util.Scanner;

// Task 3. Commands: put, take, status, where <name>, report, exit.
//
// Question: can a student be refused although another choice of lockers
// for the earlier students would have given everyone a locker?
//
// Answer: yes, if students can take their bags back. Lockers: 10 l and 20 l.
//   put A 5   -> A gets locker 1 (10 l), the smallest that fits
//   put B 5   -> B gets locker 2 (20 l), locker 1 is occupied
//   take A    -> locker 1 is free again
//   put C 15  -> refused: only locker 1 (10 l) is free and it is too small
// If A had been in locker 2 and B in locker 1, then after "take A" C would get locker 2.
// Without take the rule never fails: if the rule gives a student the smallest fitting
// locker L and some other plan gives him a bigger L', then whoever has L in that
// plan has a bag that also fits into L', so they can be swapped.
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
