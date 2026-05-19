package com.composite;

public class File extends FileSystemNode {
    private int size;

    public File(String name, int size) {
        super(name);
        if (size < 0) {
            throw new IllegalArgumentException("File size cannot be negative");
        }
        this.size = size;
    }

    @Override
    public int getSize() {
        return size;
    }

    @Override
    public void printStructure(String indent) {
        System.out.print(indent + "- File: " + name + " (" + size + " bytes)");
    }
}
