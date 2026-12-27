package com.datastructure.tree;

import java.util.HashMap;
import java.util.Map;

class LFUCache {

    class Node {

        int key;
        int value;
        int freq;

        Node prev;
        Node next;

        Node(int key, int value) {

            this.key = key;
            this.value = value;
            this.freq = 1;
        }
    }

    class DoublyLinkedList {

        Node head;
        Node tail;

        int size;

        DoublyLinkedList() {

            head = new Node(-1, -1);
            tail = new Node(-1, -1);

            head.next = tail;
            tail.prev = head;
        }

        void addFirst(Node node) {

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

            if (size == 0)
                return null;

            Node node = tail.prev;

            remove(node);

            return node;
        }
    }

    private final int capacity;

    private int minFreq = 0;

    private final Map<Integer, Node> keyMap;

    private final Map<Integer, DoublyLinkedList> freqMap;

    public LFUCache(int capacity) {

        this.capacity = capacity;

        keyMap = new HashMap<>();

        freqMap = new HashMap<>();
    }

    public int get(int key) {

        if (!keyMap.containsKey(key))
            return -1;

        Node node = keyMap.get(key);

        updateFrequency(node);

        return node.value;
    }

    public void put(int key, int value) {

        if (capacity == 0)
            return;

        if (keyMap.containsKey(key)) {

            Node node = keyMap.get(key);

            node.value = value;

            updateFrequency(node);

            return;
        }

        if (keyMap.size() == capacity) {

            DoublyLinkedList list = freqMap.get(minFreq);

            Node remove = list.removeLast();

            keyMap.remove(remove.key);
        }

        Node node = new Node(key, value);

        minFreq = 1;

        freqMap.computeIfAbsent(1,
                        k -> new DoublyLinkedList())
                .addFirst(node);

        keyMap.put(key, node);
    }

    private void updateFrequency(Node node) {

        int oldFreq = node.freq;

        DoublyLinkedList list = freqMap.get(oldFreq);

        list.remove(node);

        if (oldFreq == minFreq && list.size == 0) {

            minFreq++;
        }

        node.freq++;

        freqMap.computeIfAbsent(node.freq,
                        k -> new DoublyLinkedList())
                .addFirst(node);
    }

    public static void main(String[] args) {
        LFUCache lfuCache = new LFUCache(2);
        lfuCache.put(1, 1);
        lfuCache.put(2, 2);
        System.out.println(lfuCache.get(1)); // returns 1
        lfuCache.put(3, 3); // evicts key 2
        System.out.println(lfuCache.get(2)); // returns -1 (not found)
        System.out.println(lfuCache.get(3)); // returns 3

    }
}
