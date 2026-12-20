import java.util.NoSuchElementException;
import java.util.Scanner;

// Task 1. Input: n, then n locker sizes.
public class Task1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            int n = Integer.parseInt(scanner.next());
            LockerRoom room = new LockerRoom(n);
            for (int i = 0; i < n; i++) {
                room.addLocker(Integer.parseInt(scanner.next()));
            }
            System.out.println(room.describeAll(false));
        } catch (NumberFormatException e) {
            System.out.println("Error: the input must contain whole numbers");
        } catch (NoSuchElementException e) {
            System.out.println("Error: not enough numbers");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
