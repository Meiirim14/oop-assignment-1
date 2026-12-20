public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("the number of lockers must be positive");
        }
        lockers = new Locker[capacity];
    }

    // The room from Task 1: lockers of 10, 20, 20, 30, 50 and 80 liters.
    public static LockerRoom createStandard() {
        int[] sizes = {10, 20, 20, 30, 50, 80};
        LockerRoom room = new LockerRoom(sizes.length);
        for (int size : sizes) {
            room.addLocker(size);
        }
        return room;
    }

    public void addLocker(int size) {
        if (count == lockers.length) {
            throw new IllegalArgumentException("the locker room is full");
        }
        lockers[count] = new Locker(count + 1, size);
        count++;
    }

    // Rule 2 and rule 3.
    public Locker put(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("a student must not be null");
        }
        if (find(student.getName()) != null) {
            throw new IllegalArgumentException(student.getName() + " already has a locker");
        }
        Locker best = null;
        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];
            // lockers go in order of their numbers, so "<" keeps the smaller number on a tie
            if (l.isFree() && l.getSize() >= student.getBagSize()
                    && (best == null || l.getSize() < best.getSize())) {
                best = l;
            }
        }
        if (best == null) {
            throw new IllegalArgumentException("no free locker for " + student.getName());
        }
        best.put(student);
        return best;
    }

    public Locker take(String name) {
        Locker l = find(name);
        if (l == null) {
            throw new IllegalArgumentException(name + " has no locker");
        }
        l.take();
        return l;
    }

    // Returns the locker of the student, or null.
    public Locker find(String name) {
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree() && lockers[i].getOwner().getName().equals(name)) {
                return lockers[i];
            }
        }
        return null;
    }

    public int getCount() {
        return count;
    }

    public int getOccupiedCount() {
        int result = 0;
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree()) {
                result++;
            }
        }
        return result;
    }

    public int getFreeVolume() {
        int result = 0;
        for (int i = 0; i < count; i++) {
            if (lockers[i].isFree()) {
                result += lockers[i].getSize();
            }
        }
        return result;
    }

    public int getOccupiedVolume() {
        int result = 0;
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree()) {
                result += lockers[i].getSize();
            }
        }
        return result;
    }

    public int getBagsVolume() {
        int result = 0;
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree()) {
                result += lockers[i].getOwner().getBagSize();
            }
        }
        return result;
    }

    public String describeAll(boolean showEmpty) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            if (i > 0) {
                sb.append("\n");
            }
            sb.append(lockers[i].describe(showEmpty));
        }
        return sb.toString();
    }

    public String report() {
        int occupied = getOccupiedVolume();
        int bags = getBagsVolume();
        return describeAll(true)
                + "\nOccupied lockers: " + getOccupiedCount() + " of " + count
                + "\nFree volume: " + getFreeVolume() + " l"
                + "\nOccupied volume: " + occupied + " l (bags " + bags
                + " l, empty " + (occupied - bags) + " l)";
    }
}
