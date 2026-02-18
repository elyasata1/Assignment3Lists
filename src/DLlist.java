public class DLlist {
    public DLnode head;

    // Empty constructor - head initialized to null
    public DLlist() {
        head = null;
    }

    // Add a new DLNode with the given song to the END of the list
    public void addy(Song s) {
        DLnode newNode = new DLnode(s);
        if (head == null) {
            head = newNode;
        } else {
            DLnode current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
            newNode.prev = current;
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
            if (head != null) {
                head.prev = null;
            }
            return;
        }
        DLnode current = head;
        for (int i = 0; i < pos; i++) {
            if (current == null) {
                System.out.println("Invalid position.");
                return;
            }
            current = current.next;
        }
        if (current == null) {
            System.out.println("Invalid position.");
            return;
        }
        if (current.prev != null) {
            current.prev.next = current.next;
        }
        if (current.next != null) {
            current.next.prev = current.prev;
        }
    }

    // Return all elements as a string, each on a new line
    public String toString() {
        String result = "";
        DLnode current = head;
        while (current != null) {
            result = result + current.data + "\n";
            current = current.next;
        }
        return result;
    }
}

