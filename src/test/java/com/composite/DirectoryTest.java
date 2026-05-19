package com.composite;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DirectoryTest {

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
    void testAddValidNode() {
        Directory dir = new Directory("root");
        FileSystemNode mockNode = mock(FileSystemNode.class);
        
        when(mockNode.getSize()).thenReturn(100);
        dir.add(mockNode);
        
        assertEquals(100, dir.getSize());
    }

    @Test
    void testAddNullNodeThrowsException() {
        Directory dir = new Directory("root");
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> dir.add(null));
        assertEquals("Cannot add a null node", exception.getMessage());
    }

    @Test
    void testRemoveNode() {
        Directory dir = new Directory("root");
        FileSystemNode mockNode = mock(FileSystemNode.class);
        when(mockNode.getSize()).thenReturn(100);
        
        dir.add(mockNode);
        assertEquals(100, dir.getSize());
        
        dir.remove(mockNode);
        assertEquals(0, dir.getSize());
    }

    @Test
    void testGetSizeWithNoChildren() {
        Directory dir = new Directory("empty");
        assertEquals(0, dir.getSize());
    }

    @Test
    void testGetSizeWithFiles() {
        Directory dir = new Directory("docs");
        FileSystemNode file1 = mock(FileSystemNode.class);
        FileSystemNode file2 = mock(FileSystemNode.class);
        
        when(file1.getSize()).thenReturn(200);
        when(file2.getSize()).thenReturn(300);
        
        dir.add(file1);
        dir.add(file2);
        
        assertEquals(500, dir.getSize());
    }

    @Test
    void testGetSizeWithNestedDirectories() {
        Directory root = new Directory("root");
        Directory subDir = new Directory("subDir");
        FileSystemNode mockFile = mock(FileSystemNode.class);
        
        when(mockFile.getSize()).thenReturn(400);
        subDir.add(mockFile);
        root.add(subDir);
        
        assertEquals(400, root.getSize());
    }

    @Test
    void testPrintStructureCallsChildrenWithCorrectIndent() {
        Directory dir = new Directory("root");
        FileSystemNode mockNode1 = mock(FileSystemNode.class);
        FileSystemNode mockNode2 = mock(FileSystemNode.class);
        
        dir.add(mockNode1);
        dir.add(mockNode2);
        
        dir.printStructure("- ");
        
        verify(mockNode1).printStructure("-   ");
        verify(mockNode2).printStructure("-   ");
    }

    @Test
    void testPrintStructureOutput() {
        Directory dir = new Directory("root");
        dir.printStructure("  ");
        assertEquals("  + Dir: root" + System.lineSeparator(), outputStreamCaptor.toString());
    }
}
