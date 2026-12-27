package com.datastructure.interview2026;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

public class LockFreeStackUsingQueues<T> {
    private ConcurrentLinkedQueue<T> queue1;
    private ConcurrentLinkedQueue<T> queue2;
    private AtomicInteger size;

    public LockFreeStackUsingQueues() {
        queue1 = new ConcurrentLinkedQueue<>();
        queue2 = new ConcurrentLinkedQueue<>();
        size = new AtomicInteger(0);
    }

    // Push is lock-free and thread-safe
    public void push(T item) {
        queue1.offer(item);
        size.incrementAndGet();
    }

    // Pop with retry mechanism (optimistic locking)
    public T pop() {
        while (true) {
            int currentSize = size.get();
            if (currentSize == 0) {
                return null;
            }

            // Move elements from queue1 to queue2
            while (queue1.size() > 1) {
                T element = queue1.poll();
                if (element != null) {
                    queue2.offer(element);
                }
            }

            // Try to get the top element
            T top = queue1.poll();

            // If we successfully got the top element
            if (top != null) {
                // Swap queues
                ConcurrentLinkedQueue<T> temp = queue1;
                queue1 = queue2;
                queue2 = temp;

                // Update size
                size.decrementAndGet();
                return top;
            }

            // If we failed, retry
            // Clear queue2 for next attempt
            queue2.clear();
        }
    }

    public boolean isEmpty() {
        return size.get() == 0;
    }

    public int size() {
        return size.get();
    }

    public static void main(String[] args) {
        LockFreeStackUsingQueues<Integer> stack = new LockFreeStackUsingQueues<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        System.out.println(stack.pop()); // 3
        System.out.println(stack.pop()); // 2
        System.out.println(stack.isEmpty()); // false
        System.out.println(stack.size()); // 1
        System.out.println(stack.pop()); // 1
        System.out.println(stack.isEmpty()); // true
    }
}
