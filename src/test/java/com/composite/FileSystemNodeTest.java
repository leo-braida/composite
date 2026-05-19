package com.composite;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FileSystemNodeTest {
    private static class DummyNode extends FileSystemNode {
        public DummyNode(String name) {
            super(name);
        }

        @Override
        public int getSize() {
            return 0;
        }

        @Override
        public void printStructure(String indent) {
        }
    }

    @Test
    void testValidConstructor() {
        FileSystemNode node = new DummyNode("validName");
        assertEquals("validName", node.getName());
    }

    @Test
    void testInvalidConstructorNullNameThrowsException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> new DummyNode(null));
        assertEquals("Name cannot be null or empty", exception.getMessage());
    }

    @Test
    void testInvalidConstructorEmptyNameThrowsException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> new DummyNode(""));
        assertEquals("Name cannot be null or empty", exception.getMessage());
    }

    @Test
    void testInvalidConstructorBlankNameThrowsException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> new DummyNode("   "));
        assertEquals("Name cannot be null or empty", exception.getMessage());
    }
}
