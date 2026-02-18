public class AList {
    private Song[] data;
    private int size;
    private int maxSize;

    public AList() {
        maxSize = 10;
        data = new Song[maxSize];
        size = 0;
    }

    public void addy(Song p) {
        if (size == maxSize) {
            maxSize = maxSize * 2;
            Song[] newData = new Song[maxSize];
            for (int i = 0; i < size; i++) {
                newData[i] = data[i];
            }
            data = newData;
        }
        data[size] = p;
        size++;
    }

    public void removy(int pos) {
        if (pos < 0 || pos >= size) {
            System.out.println("Invalid position.");
            return;
        }
        for (int i = pos; i < size - 1; i++) {
            data[i] = data[i + 1];
        }
        data[size - 1] = null;
        size--;
    }

    public void print() {
        for (int i = 0; i < size; i++) {
            System.out.println(data[i]);
        }
    }
}