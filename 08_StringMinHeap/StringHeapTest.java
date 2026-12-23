package L07;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

/**
 * COSC 121 Summer 2025 Lab 7
 *
 * Unit tests for the major tasks you need to get working.
 * Do not change the existing tests (but feel free to add
 * additional tests)
 */
class StringHeapTest {
    StringHeap heap;

    @BeforeEach
    void setUp() {
        heap = new StringHeap(1);
    }
    
    @Test
    void testGetLeftChild() {
        assertEquals(7, heap.getLeftIndex(3));
        assertEquals(9, heap.getLeftIndex(4));
        assertEquals(11, heap.getLeftIndex(5));
        assertEquals(13, heap.getLeftIndex(6));
        assertEquals(15, heap.getLeftIndex(7));
    }

    @Test
    void testGetRightChild() {
        assertEquals(8, heap.getRightIndex(3));
        assertEquals(10, heap.getRightIndex(4));
        assertEquals(12, heap.getRightIndex(5));
        assertEquals(14, heap.getRightIndex(6));
        assertEquals(16, heap.getRightIndex(7));
    }

    @Test
    void testGetParent() {
        assertEquals(1, heap.getParentIndex(3));
        assertEquals(1, heap.getParentIndex(4));
        assertEquals(2, heap.getParentIndex(5));
        assertEquals(2, heap.getParentIndex(6));
        assertEquals(3, heap.getParentIndex(7));
    }

    @Test
    void testDoubleCapacity() {
        assertEquals(1, heap.getCapacity());
        heap.doubleCapacity();
        assertEquals(2, heap.getCapacity());
        heap.doubleCapacity();
        assertEquals(4, heap.getCapacity());
        heap.doubleCapacity();
        assertEquals(8, heap.getCapacity());
    }

    @Test
    void testAddingItems() {
        heap.add("d");
        heap.add("c");
        assertEquals("Heap: c, d", heap.dumpHeap());
        heap.add("e");
        assertTrue("Heap: c, d, e".equals(heap.dumpHeap()));
        heap.add("b");
        assertTrue("Heap: b, c, e, d".equals(heap.dumpHeap()));
        heap.add("a");
        assertTrue("Heap: a, b, e, d, c".equals(heap.dumpHeap()));
    }

    @Test
    void testRemoveRoot() {
        heap.add("e");
        heap.add("d");
        heap.add("c");
        heap.add("b");
        heap.add("a");

        assertEquals("a", heap.removeRoot());
        assertEquals("b", heap.removeRoot());
        assertEquals("c", heap.removeRoot());
        assertEquals("d", heap.removeRoot());
        assertEquals("e", heap.removeRoot());
    }
}