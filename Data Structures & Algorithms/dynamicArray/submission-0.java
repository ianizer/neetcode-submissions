class DynamicArray {
    private int[] array;
    private int maxIndexUsed = -1;

    public DynamicArray(int capacity) {
        array = new int[capacity];
    }

    public int get(int i) {
        return this.array[i];
    }

    public void set(int i, int n) {
        if (i > maxIndexUsed) {
            maxIndexUsed = i;
        }

        array[i] = n;
    }

    public void pushback(int n) {
        maxIndexUsed++; // add 1 to the current end of the array
        if (maxIndexUsed >= array.length) {
            resize();
        }
        array[maxIndexUsed] = n;
    }

    public int popback() {
        return array[maxIndexUsed--];
    }

    private void resize() {
        array = Arrays.copyOf(array, 2 * array.length);
    }

    public int getSize() {
        return maxIndexUsed + 1; // index starts at 0, so add 1 to get # elems.
    }

    public int getCapacity() {
        return array.length;
    }
}
