package com.datastructure.graind75.easy;

import java.util.Stack;

public class ImplementQueueUsingStacks {

    private Stack<Integer> in;
    private Stack<Integer> out;

    public ImplementQueueUsingStacks() {
        in = new Stack<>();
        out = new Stack<>();
    }

    // Enqueue
    public void push(int x) {
        in.push(x);
    }

    // Dequeue
    public int pop() {
        if (empty()) {
            return -1;
        }
        shiftStacks();
        return out.pop();
    }

    // Peek front element
    public int peek() {
        if (empty()) {
            return -1;
        }
        shiftStacks();
        return out.peek();
    }

    // Check empty
    public boolean empty() {
        return in.isEmpty() && out.isEmpty();
    }

    // Transfer elements only when needed
    private void shiftStacks() {
        if (out.isEmpty()) {
            while (!in.isEmpty()) {
                out.push(in.pop());
            }
        }
    }

}
