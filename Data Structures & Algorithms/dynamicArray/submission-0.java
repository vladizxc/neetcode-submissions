class DynamicArray {
    int[] data;
    int size;

    public DynamicArray(int capacity) {
        this.data = new int[capacity];
        this.size = 0;
    }

    public int get(int i) {
        if(i < 0 || i > size){
            throw new IndexOutOfBoundsException();
        }
        return data[i];
    }

    public void set(int i, int n) {
        if(i < 0 || i > size){
            throw new IndexOutOfBoundsException();
        }
        data[i] = n;
    }

    public void pushback(int n) {
        if(size == data.length){
            resize();
        }
        data[size] = n;
        size++;
    }

    public int popback() {
        if(size == 0) {
            throw new IllegalStateException("Array is empty!");
        }
        int res = data[size-1];
        size--;
        return res;
    }

    private void resize() {
        data = Arrays.copyOf(data, data.length * 2);
    }

    public int getSize() {
        return size;
    }

    public int getCapacity() {
        return data.length;
    }
}
