public class Locker {
    private static final int MIN_SIZE = 1;
    private static final int MAX_SIZE = 100;

    private int number;
    private int size;
    private Student owner;

    public Locker(int number, int size) {
        if (number < 1) {
            throw new IllegalArgumentException("a locker number must be positive");
        }
        if (size < MIN_SIZE || size > MAX_SIZE) {
            throw new IllegalArgumentException("a locker size must be 1-100");
        }
        this.number = number;
        this.size = size;
    }

    public boolean isFree() {
        return owner == null;
    }

    public void put(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("a student must not be null");
        }
        if (!isFree()) {
            throw new IllegalArgumentException("locker " + number + " is occupied");
        }
        if (student.getBagSize() > size) {
            throw new IllegalArgumentException("the bag does not fit into locker " + number);
        }
        owner = student;
    }

    public Student take() {
        if (isFree()) {
            throw new IllegalArgumentException("locker " + number + " is already free");
        }
        Student result = owner;
        owner = null;
        return result;
    }

    // Free liters inside the locker (the whole size if the locker is free).
    public int getEmptySpace() {
        if (isFree()) {
            return size;
        }
        return size - owner.getBagSize();
    }

    public int getNumber() {
        return number;
    }

    public int getSize() {
        return size;
    }

    public Student getOwner() {
        return owner;
    }

    public String describe(boolean showEmpty) {
        String text = "Locker " + number + " (" + size + " l): ";
        if (isFree()) {
            return text + "free";
        }
        text += owner.getName() + ", bag " + owner.getBagSize() + " l";
        if (showEmpty) {
            text += ", empty " + getEmptySpace() + " l";
        }
        return text;
    }
}
