class CustomLinkedList<T> {

    private class Node {
        T data;
        Node next;

        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;

    public void add(T data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
    }

    public T get(int index) {
        Node temp = head;
        int count = 0;

        while (temp != null) {
            if (count == index) {
                return temp.data;
            }
            temp = temp.next;
            count++;
        }

        return null;
    }

    public int size() {
        int count = 0;
        Node temp = head;

        while (temp != null) {
            count++;
            temp = temp.next;
        }

        return count;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public void remove(int index) {

        if (head == null)
            return;

        if (index == 0) {
            head = head.next;
            return;
        }

        Node temp = head;

        for (int i = 0; temp != null && i < index - 1; i++) {
            temp = temp.next;
        }

        if (temp == null || temp.next == null)
            return;

        temp.next = temp.next.next;
    }

    public void display() {
        Node temp = head;

        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
}
