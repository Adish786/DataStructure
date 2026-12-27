package com.datastructure.interview2026;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.Condition;

public class ThreadSafeStackUsingQueues<T> {
    private Queue<T> queue1;
    private Queue<T> queue2;
    private final Lock lock;
    private final Condition notEmpty;
    private int size;

    public ThreadSafeStackUsingQueues() {
        queue1 = new LinkedList<>();
        queue2 = new LinkedList<>();
        lock = new ReentrantLock();
        notEmpty = lock.newCondition();
        size = 0;
    }

    // Push operation: O(1)
    public void push(T item) {
        lock.lock();
        try {
            queue1.offer(item);
            size++;
            notEmpty.signal(); // Signal waiting threads that stack is not empty
        } finally {
            lock.unlock();
        }
    }

    // Pop operation: O(n)
    public T pop() throws InterruptedException {
        lock.lock();
        try {
            // Wait until stack is not empty
            while (size == 0) {
                notEmpty.await();
            }

            // Move all elements except last from queue1 to queue2
            while (queue1.size() > 1) {
                queue2.offer(queue1.poll());
            }

            // Get the last element (top of stack)
            T top = queue1.poll();
            size--;

            // Swap the queues
            Queue<T> temp = queue1;
            queue1 = queue2;
            queue2 = temp;

            return top;
        } finally {
            lock.unlock();
        }
    }

    // Non-blocking version of pop
    public T popNoWait() {
        lock.lock();
        try {
            if (size == 0) {
                return null;
            }

            while (queue1.size() > 1) {
                queue2.offer(queue1.poll());
            }

            T top = queue1.poll();
            size--;

            Queue<T> temp = queue1;
            queue1 = queue2;
            queue2 = temp;

            return top;
        } finally {
            lock.unlock();
        }
    }

    // Peek operation: O(n)
    public T peek() {
        lock.lock();
        try {
            if (size == 0) {
                return null;
            }

            while (queue1.size() > 1) {
                queue2.offer(queue1.poll());
            }

            T top = queue1.peek();
            queue2.offer(queue1.poll()); // Don't remove, just peek

            Queue<T> temp = queue1;
            queue1 = queue2;
            queue2 = temp;

            return top;
        } finally {
            lock.unlock();
        }
    }

    public boolean isEmpty() {
        lock.lock();
        try {
            return size == 0;
        } finally {
            lock.unlock();
        }
    }

    public int size() {
        lock.lock();
        try {
            return size;
        } finally {
            lock.unlock();
        }
    }

    public static void main(String[] args) {
        ThreadSafeStackUsingQueues<Integer> stack = new ThreadSafeStackUsingQueues<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        try {
            System.out.println(stack.pop()); // 3
            System.out.println(stack.peek()); // 2
            System.out.println(stack.pop()); // 2
            System.out.println(stack.isEmpty()); // false
            System.out.println(stack.size()); // 1
            System.out.println(stack.pop()); // 1
            System.out.println(stack.isEmpty()); // true
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
