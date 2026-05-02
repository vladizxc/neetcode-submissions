class Node{
    public int value;
    public Node next;

    public Node(int value, Node node){
        this.value = value;
        this.next = node;
    }
}

class LinkedList {
    private Node head;
    private Node tail;

    public LinkedList() {
        this.head = null;
        this.tail = null;
    }

    public int get(int index) {
        Node current_node = this.iter(index);
        if(current_node == null) return -1;
        return current_node.value; 
    }

    public void insertHead(int val) {
        Node new_head = new Node(val, head);
        head = new_head;
        if(tail == null){
            tail = head;
        }
    }

    public void insertTail(int val) {
        Node newNode = new Node(val, null);
        if (tail == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
    }

    public Node getTail() {
        return tail;
    }

    public boolean remove(int index) {
            if (head == null) return false;

    if (index == 0) {
        head = head.next;
        if (head == null) tail = null;
        return true;
    }

    Node prev = iter(index - 1);

    if (prev == null || prev.next == null) return false;

    if (prev.next == tail) {
        tail = prev;
    }

    prev.next = prev.next.next;
    return true;
    }   

public Node iter(int index) {
    Node current = head;
    int i = 0;

    while (i < index && current != null) {
        
        current = current.next;
        i++;
    }

    

    return current;
}

    public ArrayList<Integer> getValues() {
        ArrayList<Integer> result = new ArrayList<>();
        Node current = head;

        while (current != null) {
            result.add(current.value);
            current = current.next;
        }

        return result; 
    }
}
