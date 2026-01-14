package com.datastructure.interview2026;

import java.util.*;

class FreqStack {
    Map<Integer, Integer> freq;
    Map<Integer, Stack<Integer>> group;
    int maxFreq;

    public FreqStack() {
        freq = new HashMap<>();
        group = new HashMap<>();
        maxFreq = 0;
    }

    public void push(int x) {
        int f = freq.getOrDefault(x, 0) + 1;
        freq.put(x, f);
        maxFreq = Math.max(maxFreq, f);

        group.computeIfAbsent(f, z -> new Stack<>()).push(x);
    }

    public int pop() {
        Stack<Integer> stack = group.get(maxFreq);
        int x = stack.pop();

        if (stack.isEmpty()) maxFreq--;
        freq.put(x, freq.get(x) - 1);

        return x;
    }

    public static void main(String[] args) {
        FreqStack freqStack = new FreqStack();
        freqStack.push(5);
        freqStack.push(7);
        freqStack.push(5);
        freqStack.push(7);
        freqStack.push(4);
        freqStack.push(5);
        System.out.println(freqStack.pop()); // returns 5
        System.out.println(freqStack.pop()); // returns 7
        System.out.println(freqStack.pop()); // returns 5
        System.out.println(freqStack.pop()); // returns 4
    }
}
