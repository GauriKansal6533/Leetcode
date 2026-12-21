class LFUCache {
    class Node {
        int key, value, freq;
        Node prev, next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
            this.freq = 1;
        }
    }

    class DoublyList {
        Node head, tail;
        int size = 0;

        DoublyList() {
            head = new Node(0, 0);
            tail = new Node(0, 0);
            head.next = tail;
            tail.prev = head;
        }

        void add(Node node) {
            node.next = head.next;
            node.prev = head;
            head.next.prev = node;
            head.next = node;
            size++;
        }

        void remove(Node node) {
            node.prev.next = node.next;
            node.next.prev = node.prev;
            size--;
        }

        Node removeLast() {
            if (size == 0) return null;

            Node node = tail.prev;
            remove(node);
            return node;
        }
    }

    private int capacity, minFreq;
    private Map<Integer, Node> nodes;
    private Map<Integer, DoublyList> freqLists;

    public LFUCache(int capacity) {
        this.capacity = capacity;
        this.minFreq = 0;
        nodes = new HashMap<>();
        freqLists = new HashMap<>();
    }

    public int get(int key) {
        if (!nodes.containsKey(key)) return -1;

        Node node = nodes.get(key);
        increaseFrequency(node);

        return node.value;
    }

    public void put(int key, int value) {
        if (capacity == 0) return;

        if (nodes.containsKey(key)) {
            Node node = nodes.get(key);
            node.value = value;
            increaseFrequency(node);
            return;
        }

        if (nodes.size() == capacity) {
            DoublyList list = freqLists.get(minFreq);
            Node removed = list.removeLast();
            nodes.remove(removed.key);
        }

        Node node = new Node(key, value);
        nodes.put(key, node);

        freqLists.computeIfAbsent(1, x -> new DoublyList()).add(node);
        minFreq = 1;
    }

    private void increaseFrequency(Node node) {
        int oldFreq = node.freq;

        DoublyList oldList = freqLists.get(oldFreq);
        oldList.remove(node);

        if (oldFreq == minFreq && oldList.size == 0) {
            minFreq++;
        }

        node.freq++;

        freqLists.computeIfAbsent(node.freq, x -> new DoublyList())
                 .add(node);
    }
}