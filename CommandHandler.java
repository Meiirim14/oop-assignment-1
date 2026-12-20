// Reads one text command, calls the classes and returns the text to print.
// All rules live in Student, Locker and LockerRoom.
public class CommandHandler {
    private LockerRoom room;
    private boolean extended; // true: also "where" and "report" (Task 3)

    public CommandHandler(LockerRoom room, boolean extended) {
        this.room = room;
        this.extended = extended;
    }

    public String execute(String line) {
        String[] words = line.trim().split("\\s+");
        String command = words[0];
        if (command.isEmpty()) {
            return "";
        }
        try {
            if (command.equals("put")) {
                return put(words);
            } else if (command.equals("take")) {
                return take(words);
            } else if (command.equals("status")) {
                return room.describeAll(false);
            } else if (extended && command.equals("where")) {
                return where(words);
            } else if (extended && command.equals("report")) {
                return room.report();
            }
            return "Error: unknown command: " + command;
        } catch (IllegalArgumentException e) {
            return "Error: " + e.getMessage();
        }
    }

    private String put(String[] words) {
        if (words.length != 3) {
            return "Error: usage: put <name> <bagSize>";
        }
        int size;
        try {
            size = Integer.parseInt(words[2]);
        } catch (NumberFormatException e) {
            return "Error: a bag size must be a whole number";
        }
        Student student = new Student(words[1], size);
        Locker locker = room.put(student);
        return student.getName() + " -> locker " + locker.getNumber() + " (" + locker.getSize() + " l)";
    }

    private String take(String[] words) {
        if (words.length != 2) {
            return "Error: usage: take <name>";
        }
        Locker locker = room.take(words[1]);
        return words[1] + " took the bag from locker " + locker.getNumber();
    }

    private String where(String[] words) {
        if (words.length != 2) {
            return "Error: usage: where <name>";
        }
        Locker locker = room.find(words[1]);
        if (locker == null) {
            return "Error: " + words[1] + " has no locker";
        }
        return words[1] + ": locker " + locker.getNumber();
    }
}
