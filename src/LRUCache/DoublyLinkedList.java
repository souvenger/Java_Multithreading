package LRUCache;

class DoublyLinkedList<K, V> {
    private final Node<K, V> head;
    private final Node<K, V> tail;

    public DoublyLinkedList() {
        head = new Node<>(null, null);
        tail = new Node<>(null, null);

        // Link them together
        head.next = tail;
        tail.prev = head;
    }

    public void addFirst(Node<K, V> node) {
        // Insert node between head and head.next
        head.next.prev=node;
        head.next=node;
        node.next=head.next;
        node.prev=head;
    }

    public void remove(Node<K, V> node) {
        // Bypass this node by linking its neighbors
        node.next.prev=node.prev;
        node.prev.next=node.next;
    }

    public void moveToFront(Node<K, V> node) {
        remove(node);
        addFirst(node);
    }

    public Node<K, V> removeLast() {
        // Check if list is empty (only dummies present)
        if (tail.prev == head) {
            return null;
        }

        Node<K, V> last = tail.prev;
        remove(last);
        return last;
    }
}
