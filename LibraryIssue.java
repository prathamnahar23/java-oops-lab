class Library {
    int copies = 2;

    synchronized void issue(String student) {
        if (copies > 0) {
            copies--;
            System.out.println("Book issued to " + student + " | Copies left: " + copies);
        } else {
            System.out.println("No copies available for " + student);
        }
    }
}

public class LibraryIssue {
    public static void main(String[] args) {
        Library lib = new Library();
        new Thread(() -> lib.issue("Aarav")).start();
        new Thread(() -> lib.issue("Riya")).start();
        new Thread(() -> lib.issue("Kabir")).start();
    }
}
