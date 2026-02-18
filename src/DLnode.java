public class DLnode {
    public Song data;
    public DLnode next;
    public DLnode prev;

    public DLnode(Song s) {
        data = s;
        next = null;
        prev = null;
    }
}

