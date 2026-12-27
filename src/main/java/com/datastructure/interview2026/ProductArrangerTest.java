package com.datastructure.interview2026;
/*
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProductArrangerTest {

    // 1. The example from the prompt
    @Test
    void example_milkMovedToFront() {
        List<String> in = List.of("Milk", "Butter", "Bread", "Milk", "Cheese");
        List<String> expected = List.of("Milk", "Milk", "Butter", "Bread", "Cheese");
        assertEquals(expected, ProductArranger.prioritize(in, "Milk"));
    }

    // 2. Priority product not present -> input unchanged
    @Test
    void priorityNotPresent_returnsUnchanged() {
        List<String> in = List.of("Butter", "Bread", "Cheese");
        assertEquals(in, ProductArranger.prioritize(in, "Milk"));
    }

    // 3. Every element is the priority product
    @Test
    void allElementsArePriority() {
        List<String> in = List.of("Milk", "Milk", "Milk");
        assertEquals(in, ProductArranger.prioritize(in, "Milk"));
    }

    // 4. Priority product only appears at the end
    @Test
    void priorityAtEnd_isMovedToFront() {
        List<String> in = List.of("A", "B", "C", "Milk");
        assertEquals(List.of("Milk", "A", "B", "C"),
                     ProductArranger.prioritize(in, "Milk"));
    }

    // 5. Relative order of non-priority items must be preserved
    @Test
    void nonPriorityOrderPreserved() {
        List<String> in = List.of("Bread", "Milk", "Cheese", "Milk", "Butter");
        assertEquals(List.of("Milk", "Milk", "Bread", "Cheese", "Butter"),
                     ProductArranger.prioritize(in, "Milk"));
    }

    // 6. Single element (priority)
    @Test
    void singleElementPriority() {
        assertEquals(List.of("Milk"),
                     ProductArranger.prioritize(List.of("Milk"), "Milk"));
    }

    // 7. Single element (not priority)
    @Test
    void singleElementNonPriority() {
        assertEquals(List.of("Bread"),
                     ProductArranger.prioritize(List.of("Bread"), "Milk"));
    }

    // 8. Empty input
    @Test
    void emptyInput_returnsEmpty() {
        assertTrue(ProductArranger.prioritize(List.<String>of(), "Milk").isEmpty());
    }

    // 9. Null input is handled gracefully
    @Test
    void nullInput_returnsEmptyList() {
        assertTrue(ProductArranger.prioritize(null, "Milk").isEmpty());
    }

    // 10. Null priority is a no-op (returns copy, not same reference)
    @Test
    void nullPriority_returnsUnchangedCopy() {
        List<String> in = List.of("A", "B");
        assertEquals(in, ProductArranger.prioritize(in, null));
    }

    // 11. Case sensitivity (documented behavior — "milk" != "Milk")
    @Test
    void caseSensitiveByDefault() {
        List<String> in = List.of("milk", "Milk", "Bread");
        assertEquals(List.of("Milk", "milk", "Bread"),
                     ProductArranger.prioritize(in, "Milk"));
    }

    // 12. Null elements inside the list are tolerated (they just go to the "others" bucket)
    @Test
    void nullElementsInList_goToEnd() {
        List<String> in = java.util.Arrays.asList("Bread", null, "Milk");
        assertEquals(java.util.Arrays.asList("Milk", "Bread", null),
                     ProductArranger.prioritize(in, "Milk"));
    }

    // 13. Array overload
    @Test
    void arrayOverload() {
        String[] in = {"Milk", "Butter", "Bread", "Milk", "Cheese"};
        assertArrayEquals(
                new String[]{"Milk", "Milk", "Butter", "Bread", "Cheese"},
                ProductArranger.prioritize(in, "Milk"));
    }

    // 14. Does not mutate the caller's list
    @Test
    void inputListIsNotMutated() {
        List<String> in = new java.util.ArrayList<>(List.of("Bread", "Milk"));
        ProductArranger.prioritize(in, "Milk");
        assertEquals(List.of("Bread", "Milk"), in);
    }
}

 */