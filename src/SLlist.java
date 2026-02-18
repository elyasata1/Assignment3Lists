public class SLlist {
    public SLnode head;

    // Empty constructor - head initialized to null
    public SLlist() {
        head = null;
    }

    // Add a new SLNode with the given song to the END of the list
    public void addy(Song s) {
        SLnode newNode = new SLnode(s);
        if (head == null) {
            head = newNode;
        } else {
            SLnode current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }

    // Remove item at position pos, update pointers
    public void removy(int pos) {
        if (head == null || pos < 0) {
            System.out.println("Invalid position.");
            return;
        }
        if (pos == 0) {
            head = head.next;
            return;
        }
        SLnode current = head;
        for (int i = 0; i < pos - 1; i++) {
            if (current.next == null) {
                System.out.println("Invalid position.");
                return;
            }
            current = current.next;
        }
        if (current.next == null) {
            System.out.println("Invalid position.");
            return;
        }
        current.next = current.next.next;
    }

    // Return all elements as a string, each on a new line
    public String toString() {
        String result = "";
        SLnode current = head;
        while (current != null) {
            result = result + current.data + "\n";
            current = current.next;
        }
        return result;
    }
}