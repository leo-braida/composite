package com.composite;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class FileTest {

    private final PrintStream standardOut = System.out;
    private final ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();

    @BeforeEach
    public void setUp() {
        System.setOut(new PrintStream(outputStreamCaptor));
    }

    @AfterEach
    public void tearDown() {
        System.setOut(standardOut);
    }

    @Test
    void testValidConstructorAndGetSize() {
        File file = new File("document.txt", 1024);
        assertEquals("document.txt", file.getName());
        assertEquals(1024, file.getSize());
    }

    @Test
    void testConstructorWithNegativeSizeThrowsException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> new File("invalid.txt", -1));
        assertEquals("File size cannot be negative", exception.getMessage());
    }

    @Test
    void testPrintStructure() {
        File file = new File("test.txt", 500);
        file.printStructure("  ");
        assertEquals("  - File: test.txt (500 bytes)", outputStreamCaptor.toString());
    }
}
